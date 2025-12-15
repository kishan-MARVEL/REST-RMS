package com.dcl.rms.serviceimpl;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.rms.exceptions.RestaurantNotFoundByIdException;
import com.dcl.rms.exceptions.RestaurantNotFoundByLocationException;
import com.dcl.rms.exceptions.RestaurantNotFoundByOwnerException;
import com.dcl.rms.exceptions.RestaurantNotFoundByTitleException;
import com.dcl.rms.exceptions.RestaurantNotFoundByTypeException;
import com.dcl.rms.exceptions.RestaurantNotFoundException;
import com.dcl.rms.model.Restautrant;
import com.dcl.rms.repository.RestaurantRepository;
import com.dcl.rms.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	@Autowired
	private RestaurantRepository repository;

	@Override
	public Restautrant saveRestaurant(Restautrant restautrant) {

		return repository.save(restautrant);
	}

	@Override
	public List<Restautrant> fetchAllRestaurant() {
		List<Restautrant> list = repository.findAll();
		if (list.isEmpty()) {
			throw new RestaurantNotFoundException("Restaurants Not Found");
		} else {

			return list;
		}
	}

	@Override
	public Restautrant findRestaurent(int id) {
		Optional<Restautrant> optional = repository.findById(id);
		if (optional.isEmpty()) {
			throw new RestaurantNotFoundByIdException("Restaurant Not Found");
		} else {

			return optional.get();
		}
	}

	@Override
	public Restautrant mergeById(int id, Restautrant updatedRestaurant) {
		Optional<Restautrant> optional = repository.findById(id);
		if (optional.isEmpty()) {
			throw new RestaurantNotFoundByIdException("Restaurant Not Found");
		} else {
			Restautrant existingRestaurant = optional.get();
			updatedRestaurant.setId(existingRestaurant.getId());
			return repository.save(updatedRestaurant);
		}

	}

	@Override
	public Restautrant deleteRestaurant(int id) {
		Optional<Restautrant> optional = repository.findById(id);
		if (optional.isEmpty()) {
			throw new RestaurantNotFoundByIdException("Restaurant Not Found");
		} else {
			Restautrant existingRestaurant = optional.get();
			repository.delete(existingRestaurant);
			return existingRestaurant;
		}
	}

	@Override
	public List<Restautrant> findByType(String type) {

		List<Restautrant> restautrants = repository.findByType(type);
		if (restautrants.isEmpty()) {
			throw new RestaurantNotFoundByTypeException("Restaurants Not Found");
		} else {

			return restautrants;
		}
	}

	@Override
	public List<Restautrant> fetchByLocation(String location) {
		List<Restautrant> restautrants = repository.findByLocation(location);
		if (restautrants.isEmpty()) {
			throw new RestaurantNotFoundByLocationException("Restaurants Not Found");
		} else {

			return restautrants;
		}

	}

	@Override
	public List<Restautrant> displaybyOwner(String owner) {
		List<Restautrant> restautrants = repository.displaybyOwner(owner);
		if (restautrants.isEmpty()) {
			throw new RestaurantNotFoundByOwnerException("Restaurants Not Found");
		} else {
			return restautrants;
		}
	}

	@Override
	public List<Restautrant> displaybyTitle(String title) {
		List<Restautrant> restautrants = repository.displaybyTitle(title);
		if (restautrants.isEmpty()) {
			throw new RestaurantNotFoundByTitleException("Restaurants Not Found");
		} else {

			return restautrants;
		}
	}

}
