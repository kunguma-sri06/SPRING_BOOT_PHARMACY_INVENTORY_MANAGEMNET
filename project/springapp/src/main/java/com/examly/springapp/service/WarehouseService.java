package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Warehouse;

public interface WarehouseService {
    Warehouse addWarehouse(Warehouse warehouse);
    List<Warehouse> getAllWarehouses();
    Warehouse getWarehouseById(int id);
    Warehouse updateWarehouse(int id, Warehouse warehouse);

    List<Warehouse> getWarehousesByLocation(String location);
    List<Warehouse> getWarehouseByLocationAndName(String location, String name); // ✅ return list
}

