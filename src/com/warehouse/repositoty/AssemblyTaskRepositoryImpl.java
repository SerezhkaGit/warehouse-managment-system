package com.warehouse.repositoty; // Виправив опечатку в назві пакета

import com.warehouse.model.AssemblyTask;
import com.warehouse.repositoty.AssemblyTaskRepository;

import java.util.ArrayList;
import java.util.List;

public class AssemblyTaskRepositoryImpl implements AssemblyTaskRepository {

    private List<AssemblyTask> tasks = new ArrayList<>();

    @Override
    public void save(AssemblyTask task) {
        tasks.add(task);
    }

    @Override
    public List<AssemblyTask> findAllBySector(int sector) {
        List<AssemblyTask> result = new ArrayList<>();

        for (AssemblyTask task : tasks) {
            if (task.getSector() == sector) {
                result.add(task);
            }
        }

        return result;
    }
}
