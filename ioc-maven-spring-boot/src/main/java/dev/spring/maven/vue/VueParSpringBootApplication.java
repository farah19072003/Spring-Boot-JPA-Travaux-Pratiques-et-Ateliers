package dev.spring.maven.vue;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication; 
import org.springframework.context.ApplicationContext; 
import org.springframework.context.annotation.ComponentScan;

import dev.spring.maven.metier.ICandidatMetier;

@SpringBootApplication
@ComponentScan(basePackages = "dev.spring.maven")
public class VueParSpringBootApplication {
	public static void main(String[] args) { 
		ApplicationContext springContext = SpringApplication.run(VueParSpringBootApplication.class, args); 
		// récupérer un bean en spécifiant son interface
		ICandidatMetier metier = (ICandidatMetier) springContext.getBean(ICandidatMetier.class); 
		// Appeler la méthode isSucces() 
		boolean res = metier.isSucces(); 
		if (res) 
			System.out.println("Candidat réussi..."); 
		else 
			System.out.println("Candidat non réussi"); }
	}

