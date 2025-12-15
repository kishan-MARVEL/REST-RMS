package com.dcl.rms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.dcl.rms.model.Restautrant;
import com.dcl.rms.service.RestaurantService;
import com.dcl.rms.util.ResponseStructure;

//@Controller
//@ResponseBody
@RestController
public class RestaurantController {
	@Autowired
	private RestaurantService service;

	@PostMapping("/restaurents")
	public ResponseEntity<ResponseStructure<Restautrant>> addRestaurant(@RequestBody Restautrant restautrant) {

		Restautrant savedRestaurant = service.saveRestaurant(restautrant);

		ResponseStructure<Restautrant> rs = new ResponseStructure<Restautrant>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Restaurant Object Created SuccessFully");
		rs.setData(savedRestaurant);

		return new ResponseEntity<ResponseStructure<Restautrant>>(rs, HttpStatus.CREATED);
	}

	@GetMapping("/restaurents")    
	public ResponseEntity<ResponseStructure<List<Restautrant>>> findAllRestaurants() {
		List<Restautrant> restautrants = service.fetchAllRestaurant();

		ResponseStructure<List<Restautrant>> rs = new ResponseStructure<List<Restautrant>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurents Objects are Found Successfully");
		rs.setData(restautrants);

		return new ResponseEntity<ResponseStructure<List<Restautrant>>>(rs, HttpStatus.FOUND);

	}

	@GetMapping("/restaurents/id/{id}")
	public ResponseEntity<ResponseStructure<Restautrant>> findById(@PathVariable int id) {
		Restautrant restautrant = service.findRestaurent(id);

		ResponseStructure<Restautrant> rs = new ResponseStructure<Restautrant>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurent Object of Id :" + id + " is Found Successfully");
		rs.setData(restautrant);

		return new ResponseEntity<ResponseStructure<Restautrant>>(rs, HttpStatus.FOUND);

	}

	@PutMapping("/restaurents/id/{id}")
	public ResponseEntity<ResponseStructure<Restautrant>> updateById(@PathVariable int id,
			@RequestBody Restautrant updatedRestaurant) {

		Restautrant restautrantData = service.mergeById(id, updatedRestaurant);

		ResponseStructure<Restautrant> rs = new ResponseStructure<Restautrant>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Restaurent Object of Id : " + id + " is updated Successfully");
		rs.setData(restautrantData);

		return new ResponseEntity<ResponseStructure<Restautrant>>(rs, HttpStatus.OK);

	}

	@DeleteMapping("/restaurents/id/{id}")
	public ResponseEntity<ResponseStructure<Restautrant>> deleteById(@PathVariable int id) {

		Restautrant deletedestaurent = service.deleteRestaurant(id);

		ResponseStructure<Restautrant> rs = new ResponseStructure<Restautrant>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Restaurent Object of Id : " + id + " is deleted Successfully");
		rs.setData(deletedestaurent);

		return new ResponseEntity<ResponseStructure<Restautrant>>(rs, HttpStatus.OK);

	}

	@GetMapping("/restaurents/type/{type}")
	public ResponseEntity<ResponseStructure<List<Restautrant>>> findByType(@PathVariable String type) {

		List<Restautrant> list = service.findByType(type);
		
		ResponseStructure<List<Restautrant>> rs = new ResponseStructure<List<Restautrant>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurent Objects are Found Based on type");
		rs.setData(list);
		
		return new ResponseEntity<ResponseStructure<List<Restautrant>>>(rs, HttpStatus.FOUND);
		

	}

	@GetMapping("/restaurents/location/{location}")
	public ResponseEntity<ResponseStructure<List<Restautrant>>> findByLocation(@PathVariable String location) {
		
		List<Restautrant> list =  service.fetchByLocation(location);
		
		ResponseStructure<List<Restautrant>> rs = new ResponseStructure<List<Restautrant>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurent Objects are Found Based on location");
		rs.setData(list);
		
		return new ResponseEntity<ResponseStructure<List<Restautrant>>>(rs, HttpStatus.FOUND);
		
		
	}
	@GetMapping("/restaurents/owner/{owner}")
	public ResponseEntity<ResponseStructure<List<Restautrant>>> displaybyOwner(@PathVariable String owner) {

		List<Restautrant> list = service.displaybyOwner(owner);
		
		ResponseStructure<List<Restautrant>> rs = new ResponseStructure<List<Restautrant>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurent Objects are Found Based on owner");
		rs.setData(list);
		
		return new ResponseEntity<ResponseStructure<List<Restautrant>>>(rs, HttpStatus.FOUND);

	}
	
	@GetMapping("/restaurents/title/{title}")
	public ResponseEntity<ResponseStructure<List<Restautrant>>> displaybyTitle(@PathVariable String title) {
		
		List<Restautrant> list = service.displaybyTitle(title);
		
		ResponseStructure<List<Restautrant>> rs = new ResponseStructure<List<Restautrant>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Restaurent Objects are Found Based on title");
		rs.setData(list);
		
		return new ResponseEntity<ResponseStructure<List<Restautrant>>>(rs, HttpStatus.FOUND);
		
	}

}
