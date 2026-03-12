package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;

@RestController
public class SupplierOrderController 
{

    @Autowired
    SupplierOrderService service;

    // POST → Add Supplier Order
    @PostMapping("/addorder")
    public SupplierOrder addOrder(@RequestBody SupplierOrder order)
    {
        return service.addSupplierOrder(order);
    }

    // GET → View Orders
    @GetMapping("/vieworders")
    public List<SupplierOrder> getOrders()
    {
        return service.getAllOrders();
    }
}