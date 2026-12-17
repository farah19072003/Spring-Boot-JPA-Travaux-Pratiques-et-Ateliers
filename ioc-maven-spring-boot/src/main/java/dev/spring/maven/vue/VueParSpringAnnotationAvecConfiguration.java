package dev.spring.maven.vue;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext; 
import dev.spring.maven.conf.AppConfiguration; 
import dev.spring.maven.metier.ICandidatMetier;
public class VueParSpringAnnotationAvecConfiguration {
	public static void main(String[] args) { 
		// créer un contexte à partir de la configuration contenue dans la classe 
		// "AppConfiguration" 
		ApplicationContext springContext = new AnnotationConfigApplicationContext(AppConfiguration.class); 
		// récupérer un bean en spécifiant son interface 
		ICandidatMetier metier = (ICandidatMetier) springContext.getBean(ICandidatMetier.class); 
		// Appeler la méthode isSucces() 
		boolean res = metier.isSucces(); 
		if (res) System.out.println("Candidat réussi..."); 
		else System.out.println("Candidat non réussi"); }
	}

