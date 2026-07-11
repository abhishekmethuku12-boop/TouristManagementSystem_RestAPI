package com.rest.TouristManagementApi.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest.TouristManagementApi.model.Tourist;

public interface ITouristRepo extends JpaRepository<Tourist,Integer>{

}
