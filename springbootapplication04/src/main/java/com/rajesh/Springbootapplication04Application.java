package com.rajesh;

import com.rajesh.services.Amazon;
import com.rajesh.services.FedEx;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Springbootapplication04Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.run(Springbootapplication04Application.class, args);

		Amazon amz = container.getBean(Amazon.class);
		Boolean status = amz.deliverProduct(785645.23565);
		if(status == true)
		{
			System.out.println("Deliver Successfully");
		}
		else {
			System.out.println("Failed To Deliver");
		}
	}

}
