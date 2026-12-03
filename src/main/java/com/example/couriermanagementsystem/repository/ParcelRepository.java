package com.example.couriermanagementsystem.repository;

import com.example.couriermanagementsystem.entity.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParcelRepository extends JpaRepository<Parcel, Long> {

}
