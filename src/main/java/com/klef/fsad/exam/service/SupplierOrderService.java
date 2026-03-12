

package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService 
{

    @Autowired
    SupplierOrderRepository repository;

    // Add Supplier Order
    public SupplierOrder addSupplierOrder(SupplierOrder order)
    {
        return repository.save(order);
    }

    // Get All Supplier Orders
    public List<SupplierOrder> getAllOrders()
    {
        return repository.findAll();
    }
}