package com.adigitallab.service;

import com.adigitallab.aop.TrackTime;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @TrackTime
    public void processOrder()throws InterruptedException{
        Thread.sleep(1000); // simulate a slow task
    }
}
