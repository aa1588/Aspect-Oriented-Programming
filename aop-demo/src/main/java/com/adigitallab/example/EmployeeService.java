package com.adigitallab.example;

import org.springframework.stereotype.Service;


@Service
public class EmployeeService {

    public void saveEmployee(Employee e) {
        System.out.println("Saving employee " + e);
    }
}
