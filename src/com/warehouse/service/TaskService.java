package com.warehouse.service;

import com.warehouse.model.*;
import com.warehouse.repositoty.AssemblyTaskRepository;
import com.warehouse.repositoty.AssemblyTaskRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private final AssemblyTaskRepository assemblyTaskRepository;

    public TaskService(AssemblyTaskRepository assemblyTaskRepository) {
        this.assemblyTaskRepository = assemblyTaskRepository;
    }

    public AssemblyTask startCollection(int sector, User currentUser) {
        List<AssemblyTask> tasksInSector = assemblyTaskRepository.findAllBySector(sector);

        for (AssemblyTask task : tasksInSector) {
            if (task.getStatus() == TaskStatus.NEW && task.getUser() == null) {
                task.setUser(currentUser);
                task.setStatus(TaskStatus.IN_PROGRESS);

                return task;
            }
        }
        return null;
    }

    public boolean connectToBox(AssemblyTask assemblyTask, String boxBarcode) {
        if (boxBarcode != null && !boxBarcode.trim().isEmpty()) {
            assemblyTask.setBox(new Box(boxBarcode));
            return true;
        }
        return false;
    }

    public boolean pickItem(TaskItem currentItem, String scannedIndex,
                            int pickedQuantity) {

        if (scannedIndex == null ||
                !scannedIndex.equals(currentItem.getProduct().getIndex())) {
            return false;
        }
        if (pickedQuantity != currentItem.getQuantity()) {
            return false;
        }
        currentItem.setPicked(true);
        return true;
    }

    public boolean isTaskFinished(AssemblyTask task) {
        if (task == null) {
            return false;
        }

        for (TaskItem item : task.getItems()) {
            if (!item.isPicked()) {
                return false;
            }
        }
        return true;
    }

    public boolean authorizeShortage(TaskItem currentItem, int inputNumbersOfItems,
                                     String brakConfirmationCode) {
        if (inputNumbersOfItems < 0 || inputNumbersOfItems >= currentItem.getQuantity()) {
            return false;
        }
        if (brakConfirmationCode == null || !brakConfirmationCode.equals("SUPER-123")) {
            return false;
        }
        currentItem.setActualQuantity(inputNumbersOfItems);
        currentItem.setReason(ShortageReason.BRAK);
        currentItem.setPicked(true);
        return true;

    }

    public void completeTask(AssemblyTask assemblyTask) {
        for (TaskItem task : assemblyTask.getItems()) {
            if (task.getReason() == ShortageReason.BRAK) {
                assemblyTask.setStatus(TaskStatus.COMPLETED_WITH_SHORTAGE);
                return;
            }
        }
        assemblyTask.setStatus(TaskStatus.COMPLETED);
    }

    public AssemblyTask reportFullBox(AssemblyTask assemblyTask, TaskItem currentTaskItem) {
        int startIndex = assemblyTask.getItems().indexOf(currentTaskItem);
        List<TaskItem> remainingItems = new ArrayList<>(assemblyTask.getItems().subList(startIndex, assemblyTask.getItems().size()));
        assemblyTask.getItems().removeAll(remainingItems);

        AssemblyTask newAssemblyTask = new AssemblyTask(remainingItems,
                assemblyTask.getPriority(), assemblyTask.getDate(),
                assemblyTask.getTypeRoot(), assemblyTask.getSector());
        newAssemblyTask.setUser(assemblyTask.getUser());

        assemblyTask.setStatus(TaskStatus.COMPLETED_WITH_SPLIT);

        this.assemblyTaskRepository.save(newAssemblyTask);

        return newAssemblyTask;
    }

}
