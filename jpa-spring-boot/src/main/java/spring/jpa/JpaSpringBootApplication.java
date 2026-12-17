package spring.jpa;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import spring.jpa.dao.IProduitDao;
import spring.jpa.model.Produit;
@SpringBootApplication
public class JpaSpringBootApplication {
	public static void main(String[] args) {
	// référencer le contexte
	ApplicationContext contexte=
			SpringApplication.run(JpaSpringBootApplication.class, args);
	//Récupérer une implémentation de l'interface "IProduitDao" par injection de dépendance
	IProduitDao daoProduit = contexte.getBean(IProduitDao.class);
	//vider la table avant chaque lancement
	daoProduit.deleteAll();
	
	// Insérer 3 produits
	daoProduit.save(new Produit("Yahourt", 0.400, 20));
	daoProduit.save(new Produit("Farine", 1.200, 30));
	daoProduit.save(new Produit("Chocolat", 2000.0, 5));
	
	// Lister l'ensemble des produits
	System.out.println("***Liste de tous les produits:");
	System.out.println("*****************************");
	List<Produit> lp = daoProduit.findAll();
	for (Produit p : lp)
	{
	System.out.print("Designation:"+ p.getDesignation()+" , ");
	System.out.println("Prix:"+ p.getPrix());
	}
	
	// Lister tous les produits dont la designation contient "h"
	System.out.println("-------------------------------------");
	System.out.println("***Liste de tous les produits dont la designation contient 'h':");
	System.out.println("***************************************************************");
	List<Produit> lp2 = daoProduit.findByDesignation("h");
	for (Produit p : lp2)
	{
		System.out.print("Designation:"+ p.getDesignation()+" , ");
		System.out.println("Prix:"+ p.getPrix());
	}
	//Lister tous les produits dont la designation contient "h" avec le prix supp a 1000
	System.out.println("-------------------------------------");
	System.out.println("***Liste de tous les produits dont la désignation contient la lettre « h » et dont le prix est supérieur à 1000:");
	System.out.println("***************************************************************");
	List<Produit> lp3=daoProduit.findByDesignationAndPrix("h", 1000);
	for(Produit p : lp3) {
		System.out.println("Designation:"+p.getDesignation()+" , ");
		System.out.println("Prix:"+ p.getPrix());
	}
		
	}
}