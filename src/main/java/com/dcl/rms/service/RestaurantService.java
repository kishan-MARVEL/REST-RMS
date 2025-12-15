package com.dcl.rms.service;

import java.util.List;


import com.dcl.rms.model.Restautrant;

public interface RestaurantService {

	Restautrant saveRestaurant(Restautrant restautrant);

	List<Restautrant> fetchAllRestaurant();

	Restautrant findRestaurent(int id);

	Restautrant mergeById(int id, Restautrant updatedRestaurant);

	Restautrant deleteRestaurant(int id);

	List<Restautrant> findByType(String type);

	List<Restautrant> fetchByLocation(String location);

	List<Restautrant> displaybyOwner(String owner);

	List<Restautrant> displaybyTitle(String title);
	
	

}
