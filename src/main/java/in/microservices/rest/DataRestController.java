package in.microservices.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class DataRestController {

	@GetMapping("/data")
	@CircuitBreaker(name = "myCircuitBreaker", fallbackMethod = "getDataFromDb")//name same as in configured file 
	public String getData(){
		System.out.println("redis method called");
		int i=10/0;//exception arithmatic 
		return "Redis Data send to ur email" ;
	}
	
	public String getDataFromDb(Throwable t){
		System.out.println("Db method called");
		
		return "Db Data send to ur email";
	}
}
