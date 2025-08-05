package com.example.rentcity.repository;

import com.example.rentcity.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    // Có thể thêm các method tùy chỉnh nếu cần, ví dụ:
    // List<Car> findByStatus(String status);
}
