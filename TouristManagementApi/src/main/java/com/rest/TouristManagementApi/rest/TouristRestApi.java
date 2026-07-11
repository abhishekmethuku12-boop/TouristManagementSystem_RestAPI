package com.rest.TouristManagementApi.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.TouristManagementApi.exception.TouristNotFoundException;
import com.rest.TouristManagementApi.model.Tourist;
import com.rest.TouristManagementApi.service.ITouristService;

@RestController
@RequestMapping("/TouristManagementApi")
public class TouristRestApi 
{
	     @Autowired
        private ITouristService service;
	      @PostMapping("/regTourist")
	     public ResponseEntity<String> registerTourist(@RequestBody Tourist tour)
	     {
	    	      String res=service.registerTourist(tour);
	    	      
	    	      return new ResponseEntity<String>(res,HttpStatus.CREATED);
	     }
	     
	     @GetMapping("/regTourist/{id}") 
	     public ResponseEntity<?> getTourist(@PathVariable("id") Integer id)
	     {
	    	 Tourist object=service.fetchTouristbyId(id);
   	      return new ResponseEntity<Tourist>(object,HttpStatus.OK);
	     }
	     
	     
//	    	         try {
//	    	        	      Tourist object=service.fetchTouristbyId(id);
//	    	        	      return new ResponseEntity<Tourist>(object,HttpStatus.OK);
//	    	         }catch(TouristNotFoundException e) {
//	    	                  	 return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
//	    	         }
//	     }
	     
	     @GetMapping("/regalltourist") 
	     public ResponseEntity<?> getAlltourist()
	     {
	    	 
	    	 List<Tourist>object=service.fetchAllTouristInfo();
               return new ResponseEntity<List>(object,HttpStatus.OK);
	     }
	    	 
//	    	         try {
//	    	        	      List<Tourist>object=service.fetchAllTouristInfo();
//	    	        	      return new ResponseEntity<List>(object,HttpStatus.OK);
//	    	         }
//	    	         catch(Exception e) {
//	    	        	 return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
//	    	         }}
	     
	     @PutMapping("/updatetourist")
	     public ResponseEntity<String> updateTourist(@RequestBody Tourist tour)
	     {
	    	 String status=  service.updateTouristinfo(tour);
	    	 
	        return new ResponseEntity<String>(status, HttpStatus.OK);
	     }
	     
	     
//	    	      try {
//	    	    	      String status=  service.updateTouristinfo(tour);
//	    	    	        return new ResponseEntity<String>(status, HttpStatus.OK);
//	    	      }catch(Exception e)
//	    	      {
//	    	    	  return new ResponseEntity<String>("Some Problem",HttpStatus.BAD_REQUEST);
//	    	      }
	    	      
	    	      
	     
	     
	     @PatchMapping("/updatetouristbudget/{id}/{budget}")
	     public ResponseEntity<String> updateTouristBudget(@PathVariable("id")Integer id, @PathVariable("budget")String budget)
	     {
	    	    String status= service.updateBudget(id, budget);
 	        return new ResponseEntity<String>(status, HttpStatus.OK);
	     }  
//	    	      try {
//	    	    	      String status= service.updateBudget(id, budget);
//	    	    	        return new ResponseEntity<String>(status, HttpStatus.OK);
//	    	      }catch(Exception e)
//	    	      {
//	    	    	  return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
//	    	      }   
//	     }
	     @DeleteMapping("/deletData/{id}")
	     public ResponseEntity<String> deleteTourist(@PathVariable("id")Integer id)
	     {
	    	 String status=service.deleteTouristinfo(id);
 	        return new ResponseEntity<String>(status, HttpStatus.OK);
	     }
	     
//	    	      try {
//	    	    	      String status=service.deleteTouristinfo(id);
//	    	    	        return new ResponseEntity<String>(status, HttpStatus.OK);
//	    	      }catch(Exception e)
//	    	      {
//	    	    	  return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
//	    	      }	    	      
//	     }
	     
	     
}
