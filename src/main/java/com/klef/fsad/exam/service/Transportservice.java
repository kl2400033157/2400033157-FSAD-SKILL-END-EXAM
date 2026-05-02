package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.Transportrepository;

@Service
public class Transportservice 
{
    @Autowired
    private Transportrepository repository;

    // Add Transport
    public Transport addTransport(Transport transport) 
    {
        if(transport.getTransportId() == 0) 
        {
            throw new RuntimeException("Transport ID must not be null or zero");
        }
        return repository.save(transport);
    }

    // Delete Transport
    public String deleteTransport(int id) 
    {
        repository.deleteById(id);
        return "Transport Deleted Successfully";
    }
}