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
import spring.jpa.model.Employe;
import spring.jpa.model.Produit;
import spring.jpa.model.Responsable;
import spring.jpa.model.Stock;

import spring.jpa.repository.CategorieRepository;
import spring.jpa.repository.PersonneRepository;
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
    static PersonneRepository personneRepos;


    public static void main(String[] args) {

        // Référencer le contexte
        ApplicationContext contexte =
                SpringApplication.run(JpaSpringBootApplication.class, args);

        // Récupérer les implémentations des repositories
        produitRepos = contexte.getBean(ProduitRepository.class);
        categorieRepos = contexte.getBean(CategorieRepository.class);
        stockRepos = contexte.getBean(StockRepository.class);
        responsableRepos = contexte.getBean(ResponsableRepository.class);
        personneRepos = contexte.getBean(PersonneRepository.class);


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

        Responsable r1 = new Responsable("Ben Saleh", "Ali");
        Stock s1 = new Stock("1", "Tunis", r1);
        stockRepos.save(s1);

        Responsable r2 = new Responsable("Ben Ahmed", "Omar");
        Stock s2 = new Stock("2", "Sousse", r2);
        stockRepos.save(s2);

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

        p1.getStocks().add(s1);
        p1.getStocks().add(s2);
        p2.getStocks().add(s1);
        p3.getStocks().add(s2);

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

        afficherTousLesResponsables();


        // ==========================================
        // 8. MODIFIER LE RESPONSABLE DU STOCK DE GABES
        // ==========================================

        s1.setResponsable(null);
        stockRepos.save(s1);

        s4.setResponsable(r1);
        stockRepos.save(s4);


        // ==========================================
        // 9. MODIFIER LE RESPONSABLE DU STOCK DE TUNIS
        // ==========================================

        s1.setResponsable(r4);
        stockRepos.save(s1);


        // ==========================================
        // 10. AFFICHER DE NOUVEAU LES RESPONSABLES
        // ==========================================

        afficherTousLesResponsables();


        // ==========================================================
        // ==========================================================
        //   PARTIE 9 (HERITAGE) - TRAITEMENTS DU TP
        // ==========================================================
        // ==========================================================


        // ----------------------------------------------------------
        // 8.a) Ajouter l'employé "Triki" "Samir" (numéro 1)
        //      au stock de "Gabes"
        // ----------------------------------------------------------

        Employe e1 = new Employe("Triki", "Samir", 1);

        // Récupérer une référence au stock de "Gabes"
        Stock sg = stockRepos.findByAdresse("Gabes");
        e1.setStock(sg);
        personneRepos.save(e1);

        System.out.println("***********************************************");
        System.out.println(">>> 8.a : employé Triki Samir ajouté au stock de Gabes");
        System.out.println("***********************************************");

        // 8.b) Visualiser la table "employe" (stock_id = id de Gabes)
        //      -> mettre en commentaire la suite (8.c et 8.e) pour voir ce résultat


        // ----------------------------------------------------------
        // 8.c) Supprimer le stock de "Gabes"
        //      sans supprimer les employés associés
        // ----------------------------------------------------------

        // Recharger le stock de "Gabes" : la référence 'sg' obtenue avant
        // l'insertion de l'employé a une liste d'employés périmée (vide)
        sg = stockRepos.findByAdresse("Gabes");

        if (sg != null) // référence sur le stock de "Gabes"
        {
            // Récupérer tous les employés de Gabes
            Collection<Employe> le = sg.getEmployes();

            for (Employe e : le) {
                // Détacher l'employé du stock
                e.setStock(null);
                // Enregistrer dans la table "Employe"
                personneRepos.saveAndFlush(e);
            }

            // Vider la liste des employés
            le.clear();

            // Détacher le responsable du stock (sinon Hibernate refuse la
            // suppression : le responsable référencerait un stock supprimé)
            sg.setResponsable(null);
            sg = stockRepos.save(sg);

            // Supprimer le stock de "Gabes"
            stockRepos.delete(sg);

            System.out.println("***********************************************");
            System.out.println(">>> 8.c : stock de Gabes supprimé, employés conservés");
            System.out.println("***********************************************");
        }

        // 8.d) Visualiser la table "employe" (stock_id = NULL)
        //      -> mettre en commentaire 8.e pour voir ce résultat


        // ----------------------------------------------------------
        // 8.e) Affecter tous les employés libres (non associés
        //      à un stock) au stock de "Tunis"
        // ----------------------------------------------------------

        // Récupérer le stock de "Tunis"
        Stock st = stockRepos.findByAdresse("Tunis");

        // Récupérer tous les employés non associés à un stock donné
        Collection<Employe> libres = personneRepos.findAllByStockIsNull();

        if (libres != null) {
            for (Employe e : libres) {
                // Affecter l'employé au stock de "Tunis"
                e.setStock(st);
                personneRepos.saveAndFlush(e);
            }

            System.out.println("***********************************************");
            System.out.println(">>> 8.e : " + libres.size()
                    + " employé(s) affecté(s) au stock de Tunis");
            System.out.println("***********************************************");
        }

        // 8.f) Visualiser la table "employe" (stock_id = id de Tunis)
    }


    // ==========================================
    // METHODE : AFFICHER TOUS LES RESPONSABLES
    // ==========================================

    static void afficherTousLesResponsables() {

        System.out.println("***********************************************");
        System.out.println("Afficher tous les responsables avec leurs stocks");

        Collection<Responsable> lr = responsableRepos.findAll();

        for (Responsable r : lr) {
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

            System.out.println("Afficher tous les produits de la categorie [" + id + "]");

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