
package com.klef.fsad.exam.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="supplier_orders")
public class SupplierOrder 
{
    @Id
    private int supplierOrderId;   // Manually given ID

    private String name;
    private String date;
    private String status;
    private double amount;
    private String supplierName;

    public SupplierOrder() 
    {
        
    }

    public int getSupplierOrderId() 
    {
        return supplierOrderId;
    }

    public void setSupplierOrderId(int supplierOrderId) 
    {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getDate() 
    {
        return date;
    }

    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public double getAmount() 
    {
        return amount;
    }

    public void setAmount(double amount) 
    {
        this.amount = amount;
    }

    public String getSupplierName() 
    {
        return supplierName;
    }

    public void setSupplierName(String supplierName) 
    {
        this.supplierName = supplierName;
    }
}