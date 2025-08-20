package com.teke.demo.logger;

import com.teke.demo.dto.CourierDTO;
import com.teke.demo.entity.Store;
import com.teke.demo.service.ICourier;

import java.util.Date;

public class StoreLogger implements ICourier {

    private final Store store;

    public StoreLogger(Store store) {
        this.store = store;
    }

    @Override
    public void update(CourierDTO courier) {
        double distance = getDistance(courier);
        if (distance < 100) {
            Date now = courier.getEnteredAt() != null ? courier.getEnteredAt() : new Date();
            Date lastEntry = store.getCourierEntryTimes().get(courier.getName());

            if (lastEntry == null || now.getTime() - lastEntry.getTime() > 60_000) {
                System.out.println("Courier " + courier.getName() + " entered " + store.getName() + "at " + courier.getEnteredAt());
                store.getCourierEntryTimes().put(courier.getName(), now);
            }
        }
    }


    private double getDistance(CourierDTO courier) {
        double lat = store.getLat() - courier.getLat();
        double lng = store.getLng() - courier.getLng();
        return Math.sqrt(lat * lat + lng * lng);
    }
}
