package com.warehouse.repositoty;

import com.warehouse.model.AssemblyTask;

import java.util.List;

public interface AssemblyTaskRepository {
    void save(AssemblyTask task);

    List<AssemblyTask> findAllBySector(int sector);
}
