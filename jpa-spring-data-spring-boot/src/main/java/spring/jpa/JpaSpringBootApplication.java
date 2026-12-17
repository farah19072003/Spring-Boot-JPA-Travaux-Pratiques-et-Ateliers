package spring.jpa;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import spring.jpa.dao.IProduitDao;
import spring.jpa.model.Produit;
import spring.jpa.repository.ProduitRepository;
@SpringBootApplication
public class JpaSpringBootApplication {
	public static void main(String[] args) {
	// référencer le contexte
	ApplicationContext contexte=
			SpringApplication.run(JpaSpringBootApplication.class, args);
	//Récupérer une implémentation de l'interface "IProduitDao" par injection de dépendance
	ProduitRepository produitRepos = contexte.getBean(ProduitRepository.class);	//vider la table avant chaque lancement
	produitRepos.deleteAll();
	
	// Insérer 3 produits
	produitRepos.save(new Produit("Yahourt", 0.400, 20));
	produitRepos.save(new Produit("Farine", 1.200, 30));
	produitRepos.save(new Produit("Chocolat", 2000.0, 5));
	
	// Lister l'ensemble des produits
	System.out.println("***Liste de tous les produits:");
	System.out.println("*****************************");
	List<Produit> lp = produitRepos.findAll();
	for (Produit p : lp)
	{
	System.out.print("Designation:"+ p.getDesignation()+" , ");
	System.out.println("Prix:"+ p.getPrix());
	}
	
	// Lister tous les produits dont la designation contient "h"
	System.out.println("-------------------------------------");
	System.out.println("***Liste de tous les produits dont la designation contient 'h':");
	System.out.println("***************************************************************");
	List<Produit> lp2 = produitRepos.findByDesignation("h");
	for (Produit p : lp2)
	{
		System.out.print("Designation:"+ p.getDesignation()+" , ");
		System.out.println("Prix:"+ p.getPrix());
	}
	//Lister tous les produits dont la designation contient "h" avec le prix supp a 1000
	System.out.println("-------------------------------------");
	System.out.println("***Liste de tous les produits dont la désignation contient la lettre « h » et dont le prix est supérieur à 1000:");
	System.out.println("***************************************************************");
	List<Produit> lp3=produitRepos.findByDesignationAndPrix("h", 1000);
	for(Produit p : lp3) {
		System.out.println("Designation:"+p.getDesignation()+" , ");
		System.out.println("Prix:"+ p.getPrix());
	}
	
	//Mette à jour la désignation du produit ayant l’id=2 
	/*System.out.println("-------------------------------------"); 
	System.out.println("***Mise à jour du protuit (id=2) :" ); 
	System.out.println("*************************************"); 
	produitRepos.mettreAJourDesignation("Pain", 2L); 
	//Afficher le produit modifié s'il est présent 
	Produit pm= produitRepos.findById(802L).get();
	if (pm!=null ) { 
		System.out.println("Désignation:"+pm.getDesignation()); }
	else { System.out.println("Produit non existant...");
	}*/
	
	// Lister tous les produits dont le prix est supérieur à 100
	System.out.println("-------------------------------------");
	System.out.println("*** Liste des produits dont le prix est supérieur à 100 :");
	System.out.println("********************************************************");

	List<Produit> lp4 = produitRepos.findByPrixGreaterThan(100);

	for (Produit p : lp4) {
	    System.out.print("Designation : " + p.getDesignation() + " , ");
	    System.out.println("Prix : " + p.getPrix());
	}
	}
}