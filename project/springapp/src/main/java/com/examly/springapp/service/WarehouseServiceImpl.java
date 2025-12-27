package com.examly.springapp.service;

import com.examly.springapp.repository.WarehouseRepo;
import com.examly.springapp.model.Warehouse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {
    @Autowired
    private WarehouseRepo warehouseRepo;

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Warehouse getWarehouseById(int id) {
        return warehouseRepo.findById(id).orElse(null);
    }

    @Override
    public Warehouse updateWarehouse(int id, Warehouse warehouse) {
        Warehouse existing = warehouseRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(warehouse.getName());       // ✅ use name
            existing.setLocation(warehouse.getLocation());
            return warehouseRepo.save(existing);
        }
        return null;
    }

    @Override
    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepo.findByLocation(location);
    }

    @Override
    public List<Warehouse> getWarehouseByLocationAndName(String location, String name) {
        return warehouseRepo.findByLocationAndName(location, name);
    }
}