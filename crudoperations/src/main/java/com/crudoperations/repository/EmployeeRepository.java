package com.crudoperations.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.crudoperations.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
	

	Optional<Employee> findByEmail(String email);
	Optional<Employee> findByMobile(String mobile);
	Optional<Employee> existsByEmail(String email);
	Optional<Employee> existsByMobile(String mobile);
    Long countByEmail(String email);
    List<Employee> findByFirstNameStartingWith(String prefix);
    List<Employee> findByLastNameEndingWith(String suffix);
    List<Employee> findByFirstNameContaining(String firstName);
    Optional<Employee> findByEmailAndMobile(String email, String mobile);
    List<Employee> findByEmailOrMobile(String email, String mobile);
    
    @Query("select e from Employee e where e.email=:x")
	Optional<Employee> searchByEmail(@Param("x") String email);
    
    @Query("select e from Employee e where e.mobile=:x")
   	Optional<Employee> searchByMobile(@Param("x") String mobile);
    
    @Query("select e from Employee e where e.email=:x and e.mobile=:m")
	Optional<Employee> searchByEmailAndMobile( @Param("x") String email,@Param("m") String mobile);
    
    @Query("select e from Employee e where e.email=:x or e.mobile=:m")
	List<Employee> searchByEmailOrMobile( @Param("x") String email,@Param("m") String mobile);
    
    
    //Native Query
    
    @Query(value = "SELECT * FROM employee WHERE email = ?1", nativeQuery = true)
	Optional<Employee> findByEmailUsingSQl(String email);
    
    
    @Query(value = "select * from employee where email= ?1 And mobile= ?2", nativeQuery = true)
    Optional<Employee> findByEmailAndMobileUsingSql(String email, String mobile);
    
    
    
    @Query(value = "select * from employee where mobile = ?1", nativeQuery = true)
    Optional<Employee> findByMobileUsingSql(String mobile);
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
   

	

}


