package com.warehouse.service;

import com.warehouse.model.*;
import com.warehouse.repositoty.AssemblyTaskRepository;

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

        System.out.println("   [DEBUG] З бази прийшов індекс: '" + currentItem.getProduct().getIndex() + "'");
        System.out.println("   [DEBUG] Сканер передав індекс: '" + scannedIndex + "'");
        System.out.println("   [DEBUG] З бази прийшла к-ть: " + currentItem.getQuantity());
        System.out.println("   [DEBUG] Введена к-ть: " + pickedQuantity);

        if(scannedIndex == null ||
                !scannedIndex.equals(currentItem.getProduct().getIndex())) {
            return false;
        }
        if(pickedQuantity != currentItem.getQuantity()) {
            return false;
        }
        currentItem.setPicked(true);
        return true;
    }

    public boolean isTaskFinished(AssemblyTask task) {
        if(task == null) {
            return false;
        }

        for(TaskItem item : task.getItems()) {
            if(!item.isPicked()) {
                return false;
            }
        }
        return true;
    }

    public boolean authorizeShortage(TaskItem currentItem, int inputNumbersOfItems,
                                     String brakConfirmationCode){
        if(inputNumbersOfItems < 0 || inputNumbersOfItems >= currentItem.getQuantity()) {
            return false;
        }
        if(brakConfirmationCode == null || !brakConfirmationCode.equals("SUPER-123")) {
           return false;
        }
        currentItem.setActualQuantity(inputNumbersOfItems);
        currentItem.setReason(ShortageReason.BRAK);
        currentItem.setPicked(true);
        return true;

    }
}
