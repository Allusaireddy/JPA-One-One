package com.demo.service;

import java.time.LocalDate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.demo.model.Pancard;
import com.demo.model.Person;

public class TestDemo {
	
	public static void main(String[] args) {
		
	
	
	EntityManagerFactory  factory = Persistence.createEntityManagerFactory("keerthi"); 
	EntityManager entity = factory.createEntityManager();
	entity.getTransaction().begin(); 

	Pancard pc = new Pancard("GQTP3477R", LocalDate.now());
	Person person = new Person("keerthi", 32, pc);
	
	
//	entity.persist(person);
	
	Person fetched = entity.find(Person.class, 1);
	
	System.out.println(fetched.getPname());
	System.out.println(fetched.getPancard().getPanNum());
	
//	fetched.setPname("suresh");
//	fetched.getPancard().setPanNum("WW345679G");
	
//	entity.merge(fetched);
	
	entity.remove(fetched);
	
	
	entity.getTransaction().commit();
}
}
