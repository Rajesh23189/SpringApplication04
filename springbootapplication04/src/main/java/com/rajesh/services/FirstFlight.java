package com.rajesh.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary  //By default FirstFlight Bean Injected
public class FirstFlight implements IDelivery{

    public FirstFlight()
    {
        System.out.println("FirstFlight Bean Created Successfully");
    }

    @Override
    public Boolean deliverTheProduct(Double amount)
    {
        System.out.println("Product Deliver With  and FirstFlight Amount Pay "+amount);
        return true;
    }
}
