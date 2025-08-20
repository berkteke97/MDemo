package com.teke.demo.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.teke.demo.entity.Store;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Service
public class StoreService {

    private final List<Store> stores;

    public StoreService() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        InputStream inputStream = new ClassPathResource("stores.json").getInputStream();
        this.stores = mapper.readValue(inputStream, new TypeReference<List<Store>>() {
        });
    }


    public List<Store> getStores() {
        return stores; // bellekte duran listeyi dön
    }
}
