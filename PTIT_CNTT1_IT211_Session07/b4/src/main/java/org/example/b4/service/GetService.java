package org.example.b4.service;

import org.example.b4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetService {
    public String getValue(Long id){
        if(id!=1L){
            throw new ResourceNotFoundException("Resource not found");
        }
        return ""+id;
    }
}
