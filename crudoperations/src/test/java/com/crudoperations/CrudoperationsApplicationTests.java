package com.crudoperations;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import com.crudoperations.entity.Bus;
import com.crudoperations.entity.Comment;
import com.crudoperations.entity.Course;
import com.crudoperations.entity.Employee;
import com.crudoperations.entity.Hotel;
import com.crudoperations.entity.Pant;
import com.crudoperations.entity.Post;
import com.crudoperations.entity.Review;
import com.crudoperations.entity.Shirt;
import com.crudoperations.entity.Stop;
import com.crudoperations.entity.Student;
import com.crudoperations.repository.BusRepository;
import com.crudoperations.repository.CourseRepository;
import com.crudoperations.repository.EmployeeRepository;
import com.crudoperations.repository.HotelRepository;
import com.crudoperations.repository.PantRepository;
import com.crudoperations.repository.PostRepository;
import com.crudoperations.repository.ShirtRepository;
import com.crudoperations.repository.StopRepository;
import com.crudoperations.repository.StudentRepository;

@SpringBootTest
class CrudoperationsApplicationTests {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private PostRepository postRepository;
	
	@Autowired
	private HotelRepository hotelRepository;
	
	@Autowired
	private BusRepository busRepository;
	
	@Autowired
	private StopRepository stopRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private CourseRepository  courseRepository;
	
	@Autowired
	private ShirtRepository shirtRepository;
	
	@Autowired
	private PantRepository pantRepository;
	
	
	@Test
    void saveEmployee() {
		Employee emp = new Employee();
		emp.setFirstName("My MOm");
		emp.setLastName("Jaan");
		emp.setEmail("mylovely23@gmail.com");
		emp.setMobile("9142334382");
		
		employeeRepository.save(emp);
		
    	
    }
	
	@Test
	void deleteEmployee() {
		employeeRepository.deleteById(8L);
		
	}
	
	@Test
	 void findEmployeeById() {
		Optional<Employee> byId = employeeRepository.findById(3L);
		if(byId.isPresent()) {
			Employee employee = byId.get();
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
			
		}else {
			System.out.println("Data IS No PResent");
		}
		 
	 }
	
	@Test
	void findAllEmployee() {
		Iterable<Employee> employees = employeeRepository.findAll();
		for(Employee employee:employees) {
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}
		
	}
	
	@Test
	void updateEmployee() {
		Employee employee = new Employee();
		employee.setId(6L);
		employee.setFirstName("Katrina KAif");
		employee.setLastName("kaif");
		employee.setEmail("katrina23@gmail.com");
		employee.setMobile("364636722");
		employeeRepository.save(employee);
		
	}
	
	@Test
	void countEmployee() {
		
		long count = employeeRepository.count();
		System.out.println(count);
		
	}
	
	@Test
	void findByEmail() {
		Optional<Employee> opEmp = employeeRepository.findByEmail("katrina23@gmail.com");
		if(opEmp.isPresent()) {
			Employee employee = opEmp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			
		}else {
			System.out.println("No record Found");
		}
	}
	
	@Test
	void findByMobile() {
		Optional<Employee> byMobile = employeeRepository.findByMobile("9693200912");
		if(byMobile.isPresent()) {
			Employee employee = byMobile.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("No Data FOund");
		}
	}
	
	@Test
	void existByEmail() {
		Optional<Employee> val = employeeRepository.existsByEmail("talib34@gmail.com");
		System.out.println(val);
	}
	
	@Test
	void existByMobile() {
		Optional<Employee> val = employeeRepository.existsByMobile("9861939010");
		System.out.println(val);
	}
	
	@Test
	void countByEmail() {
		Long result = employeeRepository.countByEmail("ibran323@gmail.com" );
		System.out.println(result);
	}
	
	@Test
	void startingLetter() {
		List<Employee> emp = employeeRepository.findByFirstNameStartingWith("M");
		for(Employee e : emp) {
			System.out.println(e.getId());
			System.out.println(e.getFirstName());
			System.out.println(e.getLastName());
			System.out.println(e.getEmail());
			System.out.println(e.getMobile());
		}
		
		
	}
	
	@Test
	void LastLetter() {
		List<Employee> emp = employeeRepository.findByLastNameEndingWith("i");
		for (Employee e :emp) {
			System.out.println(e.getFirstName());
			System.out.println(e.getLastName());
			System.out.println(e.getMobile());
			System.out.println(e.getEmail());
		}
		
	}
	
	@Test
	void ContainingLetter() {
		List<Employee> emp = employeeRepository.findByFirstNameContaining("n");
		for(Employee e :emp) {
			System.out.println(e.getFirstName());
			System.out.println(e.getLastName());
			System.out.println(e.getEmail());
			System.out.println(e.getMobile());
		}
		
		
	}
	
	@Test
	void findByEmailAndMobile() {
		Optional<Employee> emp = employeeRepository.findByEmailAndMobile("mahjabin@gmail.com", "9861939010");
		if(emp.isPresent()) {
			Employee employee=emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getEmail());
			
		}else {
			System.out.println("Data Is not Present");
		}
		
		
	}
	
	@Test
	void findByEmailOrMobile() {
		List<Employee> emp = employeeRepository.findByEmailOrMobile("katrina23@gmail.com", "9861939010");
		for(Employee employee:emp) {
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getEmail());
			
			
		}
		
	}
	
	@Test
	void searchByEmail() {
		Optional<Employee> emp = employeeRepository.searchByEmail("musarocks23@gmail.com");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
			
		}else {
			System.out.println("Data Is not Present");
		}
		
	}
	
	@Test
	void searchByMobile() {
		Optional<Employee> emp = employeeRepository.searchByMobile("9142334382");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getEmail());
		}else {
			System.out.println("Daata Is Not Present");
		}
		
	}
	
	@Test
	void searchByEmailAndMobile() {
		Optional<Employee> emp = employeeRepository.searchByEmailAndMobile("mylove23@gmail.com", "124124124");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getEmail());
			
		}else {
			System.out.println("Data IS not Present");
		}
		
		
	}
	
	@Test
	void searchByEmailOrMobile() {
	List<Employee> emp = employeeRepository.searchByEmailOrMobile("mahjabin@gmail.com", "7992319085");
	for(Employee employee:emp) {
		System.out.println(employee.getId());
		System.out.println(employee.getFirstName());
		System.out.println(employee.getLastName());
		System.out.println(employee.getMobile());
		System.out.println(employee.getEmail());
		
	}
	
		
	}
	
	@Test
	void findByEmailUsingSql() {
		Optional<Employee> emp = employeeRepository.findByEmailUsingSQl("mahjabin@gmail.com");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getEmail());
		}else {
			System.out.println("Data IS Not Present");
		}
		
	}
	
	
	@Test
	void findByEmailAndMobileByUsingSql() {
		Optional<Employee> emp = employeeRepository.findByEmailAndMobileUsingSql("mylovely23@gmail.com", "9142334382");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data IS not PResent");
		}
	}

	@Test
	void findByMobileUsingSql() {
		Optional<Employee> emp = employeeRepository.findByMobileUsingSql("9693200912");
		if(emp.isPresent()) {
			Employee employee = emp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is Not Present");
		}
	}
	
	@Test
	void savePost() {
		Post post = new Post();
		post.setTitle("Java 11 Features");
		postRepository.save(post);
	}
	
	@Test
	void saveComment() {
		Comment comment1 = new Comment();
		comment1.setDescription("Good One");
		
		Comment comment2 = new Comment();
		comment2.setDescription("Kya bEy LAudu");
		
		List<Comment> c = new ArrayList<>();
		c.add(comment1);
		c.add(comment2);
		
		Optional<Post> oppost = postRepository.findById(1L);
		Post post = oppost.get();
		post.setComment(c);
		postRepository.save(post);
		
		
	}
	
	@Test
	void AddHotel() {
		Hotel hotel = new Hotel();
		hotel.setName("hAYATE HOTEL DUBAI");
		hotelRepository.save(hotel);
		
		
		
	}
	
	@Test
	void AddReview() {
		Optional<Hotel> ophotel = hotelRepository.findById(1l);
		Hotel hotel = ophotel.get();
		
		Review review = new Review();
		review.setRating(5);
		review.setDescription("Awesome Hotel");
		
		List<Review> reviews = new ArrayList<>();
		reviews.add(review);
		hotel.setReviews(reviews);
		
		hotelRepository.save(hotel);
		
		
	}
	
	@Test
	void  BusName() {
		Bus bus = new Bus();
		bus.setBusName("607 , Majestic City Bus");
		busRepository.save(bus);
		
	}
	
	@Test
	void StopName() {
		
		Bus bus = busRepository.findById(2L).get();
		Stop s1 = new Stop();
		s1.setStopName("Electronic City");
		
		Stop s2 = new Stop();
		s2.setStopName("Majestic City");
		
		Stop s3 = new Stop();
		s3.setStopName("Airport BEnagluru");
		
		List<Stop> stops = new ArrayList<>();
		stops.add(s1);
		stops.add(s2);
		stops.add(s3);
		
		
		
		bus.setStops(stops);
		
		busRepository.save(bus);
		
		
	}
	
	@Test
	void StudentName() {
		Student s1 = new Student();
		s1.setName("Talib Ansari");
		studentRepository.save(s1);
		
	}
	
	@Test
	void AddCourse() {
		
		Student student = studentRepository.findById(3L).get();
		Course c1 = new Course();
		c1.setCourse("Java");
		
		Course c2 = new Course();
		c2.setCourse("Pythonn");
		
		Course c3 = new Course();
		c3.setCourse("Devops");
		
		List<Course> courses = new ArrayList<>();
		courses.add(c1);
		courses.add(c2);
		courses.add(c3);
		
		student.setCourses(courses);
		
		studentRepository.save(student);
		
		
	}
	
	@Test
	void ShirtName() {
		Shirt shirts = new Shirt();
		shirts.setShirtName("Van-Heusen");
		shirtRepository.save(shirts);
		
		
	}
	
	@Test
	void PantNames() {
		Shirt shirt = shirtRepository.findById(2L).get();
		
		Pant p1 = new Pant();
		p1.setPantName("Leo nardo vinci");
		
		Pant p2 = new Pant();
		p2.setPantName("Sparky Da Vinci");
		
		Pant p3 = new Pant();
		p3.setPantName("PEpe JEans");
		
		List<Pant> pants = new ArrayList<>();
		pants.add(p1);
		pants.add(p2);
		pants.add(p3);
		
		shirt.setPants(pants);
		
		shirtRepository.save(shirt);
		
		
		
	}
	
    
  
    
   
    	
	 
	  
  
    
  
    
   
    		
    	
    	
    
	 
	
	
	
	
	
	
	
	
	
	
	

}
