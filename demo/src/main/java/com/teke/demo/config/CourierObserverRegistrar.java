package com.teke.demo.config;

import com.teke.demo.entity.Store;
import com.teke.demo.logger.StoreLogger;
import com.teke.demo.service.CourierService;
import com.teke.demo.service.StoreService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CourierObserverRegistrar {

    @Autowired
    private StoreService storeService;

    @Autowired
    private CourierService courierService;

    @PostConstruct
    public void registerObservers() {
        for (Store store : storeService.getStores()) {
            courierService.registerObserver(new StoreLogger(store));
        }
    }
}
