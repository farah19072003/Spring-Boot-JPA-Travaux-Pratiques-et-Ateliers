
package spring.jpa;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import spring.jpa.model.Categorie;
import spring.jpa.model.Produit;
import spring.jpa.model.Responsable;
import spring.jpa.model.Stock;

import spring.jpa.repository.CategorieRepository;
import spring.jpa.repository.ProduitRepository;
import spring.jpa.repository.ResponsableRepository;
import spring.jpa.repository.StockRepository;

@SpringBootApplication
public class JpaSpringBootApplication {

    // Déclaration des repositories
    static ProduitRepository produitRepos;
    static CategorieRepository categorieRepos;
    static StockRepository stockRepos;
    static ResponsableRepository responsableRepos;


    public static void main(String[] args) {

        // Référencer le contexte
        ApplicationContext contexte =
                SpringApplication.run(JpaSpringBootApplication.class, args);

        // Récupérer les implémentations des repositories
        produitRepos = contexte.getBean(ProduitRepository.class);
        categorieRepos = contexte.getBean(CategorieRepository.class);
        stockRepos = contexte.getBean(StockRepository.class);
        responsableRepos = contexte.getBean(ResponsableRepository.class);


        // ==========================================
        // 1. CREATION DES CATEGORIES
        // ==========================================

        Categorie cat1 = new Categorie("AL", "Alimentaire");
        Categorie cat2 = new Categorie("PL", "Plastique");

        categorieRepos.save(cat1);
        categorieRepos.save(cat2);


        // ==========================================
        // 2. CREATION DES RESPONSABLES ET DES STOCKS
        // ==========================================

        // Insérer un responsable et lui affecter un stock
        Responsable r1 = new Responsable("Ben Saleh", "Ali");
        Stock s1 = new Stock("1", "Tunis", r1);
        stockRepos.save(s1);

        // Insérer un responsable et lui affecter un stock
        Responsable r2 = new Responsable("Ben Ahmed", "Omar");
        Stock s2 = new Stock("2", "Sousse", r2);
        stockRepos.save(s2);

        // Insérer un responsable et lui affecter un stock
        Responsable r3 = new Responsable("Sallemi", "Samira");
        Stock s3 = new Stock("3", "Sfax", r3);
        stockRepos.save(s3);


        // Insérer un responsable sans lui affecter un stock
        Responsable r4 = new Responsable("Zouari", "Zied");
        responsableRepos.save(r4);

        // Insérer un stock sans lui affecter un responsable
        Stock s4 = new Stock("4", "Gabes");
        stockRepos.save(s4);


        // ==========================================
        // 3. CREATION DES PRODUITS
        // ==========================================

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        Date date1 = null;
        Date date2 = null;
        Date date3 = null;

        try {
            date1 = sdf.parse("2022-04-15");
            date2 = sdf.parse("2022-02-15");
            date3 = sdf.parse("2022-05-15");

        } catch (ParseException e) {
            e.printStackTrace();
        }

        Produit p1 = new Produit("Yahourt", 0.400, 20, date1, cat1);
        Produit p2 = new Produit("Chocolat", 2000.0, 5, date2, cat1);
        Produit p3 = new Produit("Panier", 1.200, 30, date3, cat2);


        // ==========================================
        // 4. ASSOCIATION PRODUITS - STOCKS
        // ==========================================

        // Utiliser les stocks déjà créés
        p1.getStocks().add(s1);
        p1.getStocks().add(s2);

        p2.getStocks().add(s1);

        p3.getStocks().add(s2);


        // Enregistrement des produits
        produitRepos.save(p1);
        produitRepos.save(p2);
        produitRepos.save(p3);


        // ==========================================
        // 5. AFFICHER TOUS LES PRODUITS
        // ==========================================

        afficherTousLesProduits();


        // ==========================================
        // 6. AFFICHER LES PRODUITS D'UNE CATEGORIE
        // ==========================================

        afficherTousLesProduitsDeLaCategorie(cat1.getId());


        // ==========================================
        // 7. AFFICHER TOUS LES RESPONSABLES AVEC LEURS STOCKS
        // ==========================================

        System.out.println("***********************************************");
        System.out.println("Afficher tous les responsables avec leurs stocks");

        Collection<Responsable> lr = responsableRepos.findAll();

        for (Responsable r : lr) {
            System.out.println(r);
        }

        System.out.println("***********************************************");


        // ==========================================
        // 8. MODIFIER LE RESPONSABLE DU STOCK DE GABES
        // ==========================================

        // Rendre Ali Ben Saleh responsable du stock de Gabes

        s1.setResponsable(null);
        stockRepos.save(s1);

        s4.setResponsable(r1);
        stockRepos.save(s4);


        // ==========================================
        // 9. MODIFIER LE RESPONSABLE DU STOCK DE TUNIS
        // ==========================================

        // Rendre Zied Zouari responsable du stock de Tunis

        s1.setResponsable(r4);
        stockRepos.save(s1);


        // ==========================================
        // 10. AFFICHER DE NOUVEAU LES RESPONSABLES
        // ==========================================

        System.out.println("***********************************************");
        System.out.println("Afficher tous les responsables avec leurs stocks");

        Collection<Responsable> lr2 = responsableRepos.findAll();

        for (Responsable r : lr2) {
            System.out.println(r);
        }

        System.out.println("***********************************************");

    }


    // ==========================================
    // METHODE : AFFICHER TOUS LES PRODUITS
    // ==========================================

    static void afficherTousLesProduits() {

        System.out.println("***************************************");
        System.out.println("Afficher tous les produits...");

        List<Produit> lp = produitRepos.findAll();

        for (Produit p : lp) {
            System.out.println(p);
        }

        System.out.println("***************************************");
    }


    // ==========================================
    // METHODE : AFFICHER LES PRODUITS D'UNE CATEGORIE
    // ==========================================

    static void afficherTousLesProduitsDeLaCategorie(Long id) {

        System.out.println("***************************************");

        Categorie cD = categorieRepos.findById(id).orElse(null);

        if (cD != null) {

            System.out.println(
                "Afficher tous les produits de la categorie [" + id + "]"
            );

            Collection<Produit> lC = cD.getProduits();

            for (Produit p : lC) {
                System.out.println(p);
            }

        } else {
            System.out.println("Categorie non existante...");
        }

        System.out.println("***************************************");
    }

}
