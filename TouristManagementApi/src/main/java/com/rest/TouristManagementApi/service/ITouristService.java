package com.rest.TouristManagementApi.service;

import java.util.List;

import com.rest.TouristManagementApi.exception.TouristNotFoundException;
import com.rest.TouristManagementApi.model.Tourist;

public interface ITouristService 
{
     String registerTourist(Tourist tour);
     Tourist fetchTouristbyId(Integer id) ;
     List<Tourist> fetchAllTouristInfo();
      String updateBudget(Integer id,String Budget);
     String updateTouristinfo(Tourist tour);
     String deleteTouristinfo(Integer id);
    
}
