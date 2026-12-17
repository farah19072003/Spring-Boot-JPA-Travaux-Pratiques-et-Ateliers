package vue; 
import dao.CandidatDaoImpl; 
import metier.CandidatMetierImpl; 
public class VueParInstanciationStatique { 
	public static void main(String[] args) {
		CandidatDaoImpl dao = new CandidatDaoImpl();
		CandidatMetierImpl metier = new CandidatMetierImpl();
		/* * Injection de dépendance par instanciation statique */ 
		metier.setDao(dao);
		//injection de dépendance par méthode (setter) 
		boolean res= metier.isSucces();
		if (res) 
			System.out.println("Candidat réussi");
		else 
			System.out.println("Candidat non réussi");
		}
}
	
