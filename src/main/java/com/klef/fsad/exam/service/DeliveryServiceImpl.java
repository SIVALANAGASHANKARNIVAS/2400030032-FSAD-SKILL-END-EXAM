package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryServiceImpl implements DeliveryService
{
    @Autowired
    private DeliveryRepository repository;

    @Override
    public String addDelivery(Delivery delivery) 
    {
        repository.save(delivery);
        return "added successfully";
    }

    @Override
    public String deleteorder(int id) 
    {
        Optional<Delivery> optionaldelivery = repository.findById(id);

        if(optionaldelivery.isPresent())
        {
            Delivery d = optionaldelivery.get();
            repository.delete(d);

            return "Delivery Deleted Successfully";
        }
        else
        {
            return "Delivery ID Not Found to Delete";
        }
    }
}