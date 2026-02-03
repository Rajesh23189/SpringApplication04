package com.rajesh.services;

import org.springframework.stereotype.Service;

@Service
public class FedEx implements IDelivery{

    public FedEx()
    {
        System.out.println("FedEx Bean Created");
    }
    @Override
    public Boolean deliverTheProduct(Double amount)
    {
        System.out.println("Product Deliver With FedEx and Amount Pay "+amount);
        return true;
    }
}
