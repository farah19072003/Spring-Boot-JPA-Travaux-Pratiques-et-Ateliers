package dev.spring.maven.dao; 
import org.springframework.stereotype.Repository;
@Repository (value="daoBean")
public class CandidatDaoAnnotationImpl implements ICandidatDao {
	public int getScore() {
		/* * lire la valeur à partir d'un fichier texte */
		return 20; 
		}
	}