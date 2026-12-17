package spring.jpa;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import spring.jpa.model.Categorie;
import spring.jpa.model.Produit;
import spring.jpa.repository.CategorieRepository;
import spring.jpa.repository.ProduitRepository;
@SpringBootApplication
public class JpaSpringBootApplication {
	static ProduitRepository produitRepos ;
	//Récupérer une implémentation de l'interface "CategorieRepository" par injection de dépendance
	static CategorieRepository categorieRepos;
	public static void main(String[] args) {
		//référencer le contexte
		ApplicationContext contexte =
		SpringApplication.run(JpaSpringBootApplication.class, args);
		//Récupérer une implémentation de l'interface "ProduitRepository" par injection de dépendance
		produitRepos =contexte.getBean(ProduitRepository.class);
		
		//Récupérer une implémentation de l'interface "CategorieRepository" par injection de dépendance
		categorieRepos =contexte.getBean(CategorieRepository.class);
		//créer deux catégories;
		Categorie cat1 = new Categorie("AL", "Alimentaire");
		Categorie cat2 = new Categorie("PL", "Plastique");
		//Attacher les deux catégories à la BD (insertion)
		categorieRepos.save(cat1);
		categorieRepos.save(cat2);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		java.util.Date date1 = null;
		java.util.Date date2 = null;
		java.util.Date date3 = null;
		try {
			date1 = sdf.parse("2022-04-15");
			date2 = sdf.parse("2022-02-15");
			date3 = sdf.parse("2022-05-15");
		} catch (ParseException e) {
			//TODO Auto-generated catch block
			e.printStackTrace();
		}
		//Insérer 3 produits
		Produit p1 =new Produit("Yahourt", 0.400, 20, date1 , cat1);
		Produit p2 =new Produit("Chocolat", 2000.0, 5, date2, cat1);
		Produit p3 =new Produit("Panier", 1.200, 30, date3, cat2);
		produitRepos.save(p1);
		produitRepos.save(p2);
		produitRepos.save(p3);
		
		//Afficher la liste des produits
		afficherTousLesProduits();
		
		//Afficher la liste des produits d'une catégorie donnée
		afficherTousLesProduitsDeLaCategorie(1L);
		
		//Modifier la catégorie d'un produit
		p1.setCategorie(cat2);
		
		//Synchroniser avec la BD
		//produitRepos.saveAndFlush(p1);
		//Afficher la liste des produits d'une catégorie donnée
		//afficherTousLesProduitsDeLaCategorie(1L);
		afficherTousLesProduitsDeLaCategorie(1L);
		//Supprimer la catégorie ayant l’id :2
		System.out.println("*********************************");
		System.out.println("Suppression de la categorie[2]...");
		Categorie cs = categorieRepos.getOne(2L);
		if (cs!=null) categorieRepos.delete(cs);
		System.out.println("*********************************");
		//Afficher la liste des produits
		afficherTousLesProduits();
		
		//Modifier une catégorie existante par l'ajout d'un nouveu produit
		Produit p4 =new Produit("ADOL", 7.400, 20, date1 );
		p4.setCategorie(cat1);
		cat1.getProduits().add(p4);
		categorieRepos.save(cat1);
		//Afficher la liste des produits
		afficherTousLesProduits();
		
		//Insérer une nouvelle catégorie avec l'ajout d'un nouveu produit
		Produit p5 =new Produit("Stylo", 0.400, 20, date1 );
		Categorie cat3 = new Categorie("BR", "Bureautique");
		p5.setCategorie(cat3);
		cat3.getProduits().add(p5);
		categorieRepos.save(cat3);
		//Afficher la liste des produits
		afficherTousLesProduits();
		
		}
		static void afficherTousLesProduits()
		{
		System.out.println("***************************************");
		System.out.println("*** Liste de tous les produits ***");
		System.out.println("***************************************");
		// Lister l'ensemble des produits
		List<Produit> lp = produitRepos.findAll();
		for (Produit p : lp)
		{
		System.out.println(p);
		}
		System.out.println("***************************************");
		
		
		}
	static void afficherTousLesProduitsDeLaCategorie(Long id)
	{
		System.out.println("*******************************************************");
		System.out.println("*** Liste de tous les produits de la catégorie["+id+"] ***");
		System.out.println("*******************************************************");
		// récupérer l'entité "Catégorie" ayant l'id en paramètres
		Categorie cD = categorieRepos.getOne(id);
		if (cD !=null)
		{
			// Lister l'ensemble des produits
			Collection <Produit> lC = cD.getProduits();
		for (Produit p : lC)
		{
			System.out.println(p);
		}
		}
		else
		{
			System.out.println("catégorie non existante...");
		}
			System.out.println("***************************************");
		}

}