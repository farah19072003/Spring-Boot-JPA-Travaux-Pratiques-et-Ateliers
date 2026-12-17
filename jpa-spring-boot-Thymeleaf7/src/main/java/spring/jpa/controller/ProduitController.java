package spring.jpa.controller;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.data.domain.Page; import org.springframework.data.domain.PageRequest; import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import spring.jpa.model.Categorie;
import spring.jpa.model.Produit;
import spring.jpa.repository.CategorieRepository;
import spring.jpa.repository.ProduitRepository;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import spring.jpa.model.Produit;
import spring.jpa.repository.ProduitRepository;

@Controller       // pour déclarer un contrôleur 
@RequestMapping (value = "/produit")  // nom logique dans l'URL pour accéder au contrôleur 
public class ProduitController {  
	@Autowired       // pour l'injection de dépendances  
	private ProduitRepository produitRepos;
	
	@Autowired
	private CategorieRepository categorieRepos;
	
	// Nom logique pour accéder à l'action "index"
	@RequestMapping(value = "/index")
	public String index(
	        Model model,

	        // Paramètre pour le numéro de la page (0 par défaut)
	        @RequestParam(name = "page", defaultValue = "0") int p,

	        // Paramètre "motCle"
	        @RequestParam(name = "motCle", defaultValue = "") String mc,

	        // Paramètre "typeProduit"
	        @RequestParam(name = "typeProduit", defaultValue = "Tous") String tp
	) {

	    // Déclarer une page de produits
	    Page<Produit> pg = null;

	    if (tp.equals("Tous")) {
	        // Récupérer tous les produits (actifs et non actifs)
	        // Récupérer la page numéro "p" (de taille 6)
	        pg = produitRepos.findByDesignationLike(
	                "%" + mc + "%",
	                PageRequest.of(p, 6)
	        );
	    } else {

	        if (tp.equals("Actifs")) {
	            // Récupérer uniquement les produits actifs
	            // Récupérer la page numéro "p" (de taille 6)
	            pg = produitRepos.findByDesignationLikeAndActif(
	                    "%" + mc + "%",
	                    true,
	                    PageRequest.of(p, 6)
	            );

	        } else {

	            if (tp.equals("NonActifs")) {
	                // Récupérer uniquement les produits non actifs
	                // Récupérer la page numéro "p" (de taille 6)
	                pg = produitRepos.findByDesignationLikeAndActif(
	                        "%" + mc + "%",
	                        false,
	                        PageRequest.of(p, 6)
	                );
	            }
	        }
	    }

	    // Nombre total des pages
	    int nbrePages = pg.getTotalPages();

	    // Créer un tableau d'entiers qui contient les numéros des pages
	    int[] pages = new int[nbrePages];

	    for (int i = 0; i < nbrePages; i++) {
	        pages[i] = i;
	    }

	    // Placer le tableau dans le Model
	    model.addAttribute("pages", pages);

	    // Placer la page des produits dans le Model
	    model.addAttribute("pageProduits", pg);

	    // Retourner le numéro de la page courante
	    model.addAttribute("pageCourante", p);

	    // Retourner la valeur du mot clé
	    model.addAttribute("motCle", mc);

	    // Retourner la valeur du typeProduit
	    model.addAttribute("typeProduit", tp);

	    // Retourner le nom de la vue WEB à afficher
	    return "produits";
	}
	@RequestMapping(value="/form", method=RequestMethod.GET)
	public String formProduit(Model model) {

	    // Ajouter un nouveau produit
	    model.addAttribute("produit", new Produit());

	    // Récupérer toutes les catégories depuis la BD
	    model.addAttribute("categories", categorieRepos.findAll());

	    // Afficher le formulaire
	    return "formProduit";
	}
	@RequestMapping(value="/save", method=RequestMethod.POST)
	public String save(Model model,
	                   @Valid Produit produit,
	                   BindingResult bindingResult,
	                   @RequestParam("categorieId") Long categorieId) {

	    if(bindingResult.hasErrors()) {
	        model.addAttribute("categories", categorieRepos.findAll());
	        return "formProduit";
	    }

	    // Récupérer la catégorie sélectionnée
	    Categorie categorie = categorieRepos.findById(categorieId).orElse(null);

	    // Affecter la catégorie au produit
	    produit.setCategorie(categorie);

	    // Enregistrer le produit
	    produitRepos.save(produit);

	    return "confirmation";
	}
	@RequestMapping(value="/delete",method=RequestMethod.GET)  
	public String delete (Long id, int page, String motCle)    {     
		produitRepos.deleteById(id);     
		return "redirect:index?page="+page+"&motCle="+motCle;  
		} 
	
	@RequestMapping(value="/edit", method=RequestMethod.GET)
	public String edit(Model model, @RequestParam(name="id") Long id) {

	    Produit p = produitRepos.findById(id).orElse(null);

	    model.addAttribute("produit", p);

	    // Charger les catégories pour le SELECT
	    model.addAttribute("categories", categorieRepos.findAll());

	    return "editProduit";
	}
	

	@RequestMapping(value="/update", method=RequestMethod.POST)
	public String update(Model model,
	                     @Valid Produit produit,
	                     BindingResult bindingResult,
	                     @RequestParam(name="categorieId") Long categorieId) {

	    if (bindingResult.hasErrors()) {
	        model.addAttribute("categories", categorieRepos.findAll());
	        return "editProduit";
	    }

	    // Récupérer la catégorie sélectionnée
	    Categorie categorie =
	            categorieRepos.findById(categorieId).orElse(null);

	    // Affecter la catégorie au produit
	    produit.setCategorie(categorie);

	    // Enregistrer les modifications
	    produitRepos.save(produit);

	    return "confirmation";
	}

}

	
		
	
