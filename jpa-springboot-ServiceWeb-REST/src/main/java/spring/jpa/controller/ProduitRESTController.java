package spring.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController; 

import spring.jpa.model.Produit; 
import spring.jpa.repository.ProduitRepository; 

@RestController // pour déclarer un service web de type REST 
@RequestMapping("/produits")  //    http://localhost:8080/produits  
public class ProduitRESTController {
	
	@Autowired
	private ProduitRepository produitRepos;
	
	@RequestMapping(value ="/index" ,method = RequestMethod.GET)  	
	public String accueil() {
		return "bienvenu au service Web REST 'produis'..." ;
	}
	@GetMapping(value="/",  
			// specifier le format de retour en XML 
			produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE} )
	public List<Produit> getAllProduits(){
		return produitRepos.findAll();
	}
	@GetMapping( value= "/{id}",produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE}  ) 
	public Produit getProduit(@PathVariable Long id)  { 
		Produit p =produitRepos.findById(id).get(); 
		return p;
	} 
	
	@GetMapping(value="/delete/{id}")
	public void deleteProduit(@PathVariable Long id) {
		produitRepos.deleteById(id);
	}
	
	@PostMapping(value="/",produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE}
			,consumes= { MediaType.APPLICATION_JSON_VALUE }  
	)
	public Produit saveProduit(@RequestBody Produit p) {
		return produitRepos.save(p);
	}
	@PutMapping(value="/",produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public Produit updateProduit(@RequestBody Produit p) {
		return produitRepos.save(p);
	}
	
	@DeleteMapping( 
			// spécifier le path de la méthode 
			value = "/")    
	public void deleteProduit(@RequestBody Produit p)  { 
		produitRepos.delete(p); 
		}
	
	
}
