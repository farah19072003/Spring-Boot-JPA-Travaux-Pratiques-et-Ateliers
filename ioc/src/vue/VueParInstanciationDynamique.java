package vue; 
import java.io.File; 
import java.lang.reflect.Method; 
import java.util.Scanner; 
import dao.ICandidatDao; 
import metier.ICandidatMetier; 
public class VueParInstanciationDynamique {
	public static void main(String[] args) {
		/* * Injection de dépendance par instanciation dynamique (fichier texte) */ 
		try {
			Scanner scanner = new Scanner(new File("config.txt"));
			// lire le nom de la classe Dao 
			String daoCandidatClassName= scanner.nextLine();
			//Charger la classe Dao 
			Class classeDao= Class.forName(daoCandidatClassName);
			// Créer une instance de cette calsse 
			ICandidatDao dao =(ICandidatDao) classeDao.newInstance();
			// lire le nom de la classe Metier 
			String metierCandidatClassName= scanner.nextLine(); 
			//Charger la classe Metier 
			Class classeMetier= Class.forName(metierCandidatClassName);
			// Créer une instance de cette calsse 
			ICandidatMetier metier =(ICandidatMetier) classeMetier.newInstance();
			//Appel dynamiquement de la méthode setDao 
			Method m = classeMetier.getMethod("setDao", ICandidatDao.class); 
			m.invoke(metier, dao); 
			boolean res= metier.isSucces();
			if (res) 
				System.out.println("Candidat réussi"); 
			else 
				System.out.println("Candidat non réussi");
			} catch (Exception e) {
				e.printStackTrace(); 
				} 
		}}