package dev.spring.maven.vue;
import org.springframework.context.ApplicationContext; 
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import dev.spring.maven.metier.ICandidatMetier;
public class VueParSpringAnnotation {
	public static void main(String[] args) { 
		// Lire les annotations 
		ApplicationContext springContext =
				new AnnotationConfigApplicationContext( 
						"dev.spring.maven.dao", 
						"dev.spring.maven.metier"); 
		// récupérer un bean en spécifiant son interface 
		ICandidatMetier metier = (ICandidatMetier) 
				springContext.getBean(ICandidatMetier.class);
		// Appeler la méthode isSucces() 
		boolean res = metier.isSucces(); 
		if (res) System.out.println("Candidat réussi"); 
		else System.out.println("Candidat non réussi"); 
		}
	}

