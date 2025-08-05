package com.example.rentcity.controller;

import com.example.rentcity.entity.Car;
import com.example.rentcity.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CarController {

    @Autowired
    private CarRepository carRepository;

    // Hiển thị danh sách xe
    @GetMapping("/cars")
    public String showCars(Model model) {
        List<Car> carList = carRepository.findAll();
        model.addAttribute("cars", carList);
        return "cars/list"; // Thymeleaf sẽ map đến: templates/cars/list.html
    }
}