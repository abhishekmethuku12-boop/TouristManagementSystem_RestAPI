package com.rest.TouristManagementApi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rest.TouristManagementApi.dao.ITouristRepo;
import com.rest.TouristManagementApi.exception.TouristNotFoundException;
import com.rest.TouristManagementApi.model.Tourist;

@Service
public class TouristService implements ITouristService 
{

	@Autowired
	private ITouristRepo repo;
	
	
	public String registerTourist(Tourist tour) {
		
		Tourist tor=repo.save(tour);
		return "Tourist info Registerd with the Id"+tor.getId() ;
	}

	
	public Tourist fetchTouristbyId(Integer id) throws TouristNotFoundException {
		//Optional<Tourist> optional = repo.findById(id);
//		if(optional.isPresent()) {
//			return optional.get();
//		}
//		else
//			throw new TouristNotFoundException("Tourist Not Found with given id!");
		return repo.findById(id).orElseThrow(()->new TouristNotFoundException("Tourist Not Found with given id!"));
	}

	
	public List<Tourist> fetchAllTouristInfo() {
		
		return repo.findAll();		
	}


	@Override
	public String updateTouristinfo(Tourist tour)  {
		Optional<Tourist> optional = repo.findById(tour.getId());
		if(optional.isPresent()) {
			repo.save(tour);
			return"Tourist Info Updated ";
		}
		else
			 throw new TouristNotFoundException("Tourist With Given Info is not Found");
		
	}


	@Override
	public String deleteTouristinfo(Integer id) {
		Optional<Tourist> optional = repo.findById(id);
		if(optional.isPresent())
		{
		    repo.deleteById(id);
		    return "Tourist Record Deleted";
		}
		else
			throw new TouristNotFoundException("Tourist With Given Info is not Found");
		
	}


	@Override
	public String updateBudget(Integer id,String budget) {
		
		Optional<Tourist> optional = repo.findById(id);
		if(optional.isPresent()) {
		   Tourist tour = optional.get();
		   tour.setBuget(budget);
		   repo.save(tour);
		   return "Updated Budget Sucessfully";
		}
		else
		 throw new TouristNotFoundException("Tourist With Given Info is not Found");
		
	}

}
