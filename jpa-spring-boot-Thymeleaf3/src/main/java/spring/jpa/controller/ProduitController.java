package spring.jpa.controller;  import org.springframework.beans.factory.annotation.Autowired; import org.springframework.data.domain.Page; import org.springframework.data.domain.PageRequest; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.RequestMapping; import org.springframework.web.bind.annotation.RequestParam; import spring.jpa.model.Produit; import spring.jpa.repository.ProduitRepository;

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
	@RequestMapping (value = "/index")  // nom logique pour accéder à l'action "index" ou méthode "index  
	public String index (Model model,
			// paramètre pour le numero de la page (0 par défaut)    
			@RequestParam (name="page" , defaultValue ="0") int p)    {
		// récupérer la page numero "p" (de taille 5)   
		Page <Produit> pg = produitRepos.findAll( PageRequest.of(p, 6));   
		// nombre total des pages   
		int nbrePages =pg.getTotalPages();  // créer un tableau d'entier pour contenir les numéros des pages   
		int [] pages = new int[nbrePages];
		for(int i= 0 ; i< nbrePages; i++)   { 
			pages[i]=i; 
			}  // placer le tableau dans le "Model"   
		model.addAttribute("pages", pages);   // placer la page des produits dans le "Model" comme un attribut"   
		model.addAttribute("pageProduits", pg);     //retourner le nom de la vue WEB à afficher   
		model.addAttribute("pageCourante",p); 
		
		return "produits";    }
		}
	
