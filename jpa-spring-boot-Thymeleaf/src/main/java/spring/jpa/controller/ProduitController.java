package spring.jpa.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import spring.jpa.model.Produit;
import spring.jpa.repository.ProduitRepository;

@Controller // pour déclarer un contrôleur 
@RequestMapping (value = "/produit")// nom logique dans l'URL pour accéder au contrôleur
public class ProduitController {
	@Autowired // pour l'injection de dépendances 
	private ProduitRepository produitRepos; 
	
	@RequestMapping (value = "/index") // nom logique pour accéder à l'action "index" ou méthode "index 
	public String index (Model model) { 
		//récupérer la liste des produits à partir de la couche "service" 
		List <Produit> lp = produitRepos.findAll();
		// placer la liste des produits dans le "Model" comme un attribut" 
		model.addAttribute("produits", lp);
		//retourner le nom de la vue WEB à afficher 
		return "produits";
		
	}
}
