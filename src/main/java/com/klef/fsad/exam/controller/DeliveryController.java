package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/deliveryapi")
public class DeliveryController 
{
    @Autowired
    private DeliveryService service;
    
    @PostMapping("/add")
    public ResponseEntity<String> addDelivery(@RequestBody Delivery d)
    {
        String delivery = service.addDelivery(d);
        return ResponseEntity.status(200).body(delivery); 
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteDelivery(@RequestParam int id)
    {
        String output = service.deleteorder(id);
        return ResponseEntity.status(200).body(output);
    }
}