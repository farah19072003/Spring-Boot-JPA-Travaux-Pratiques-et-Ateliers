package vue; 
import org.springframework.context.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext; 
import metier.ICandidatMetier; 
public class VueParSpringAnnotationContexte {
	public static void main(String[] args) {
		/* * Injection de dépendance avec Spring par Annotation */ 
		// Spécifier les packages dans lesquels Spring cherche et lit les annotations 
		ApplicationContext springContext = new AnnotationConfigApplicationContext("dao", "metier"); 
		//récupérer un bean en spécifiant uniquement son interface 
		ICandidatMetier metier =(ICandidatMetier) springContext.getBean(ICandidatMetier.class); 
		//Appeler la méthode isSucces() 
		boolean res= metier.isSucces(); 
		if (res) 
			System.out.println("Candidat réussi");
		else System.out.println("Candidat non réussi");
		}
	}
	
