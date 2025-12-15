package com.dcl.rms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dcl.rms.model.Restautrant;
@Repository
public interface RestaurantRepository extends JpaRepository<Restautrant, Integer> {
	
	//SpringFramework Automatically Give ProxyImplementation to RestaurantRepository and
	    //in that these methods are present
	
	//save(Restaurant r)
	//findById(int resId)
	//findAll()
	//delete(Restaurant r)
	//deleteById(int resId)
	
	
	List<Restautrant> findByType(String type);
	List<Restautrant> findByLocation(String location);
	
	//HQL Query
	@Query("FROM Restautrant r WHERE r.title=?1")
	List<Restautrant> displaybyTitle(String title);

	//SQL Query
//	@Query(value = "SELECT * FROM restaurants WHERE owner=?1", nativeQuery = true)
	@Query(value = "SELECT * FROM restaurants WHERE owner=:own", nativeQuery = true)
	List<Restautrant> displaybyOwner(@Param("own") String owner);
}
