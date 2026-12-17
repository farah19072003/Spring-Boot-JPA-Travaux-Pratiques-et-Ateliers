package dev.spring.maven.metier; 
import javax.annotation.Resource; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import dev.spring.maven.dao.ICandidatDao;

@Service 
public class CandidatMetierAnnotationImpl implements ICandidatMetier {
	@Autowired //pour injecter un bean de type ICandidatDao 
	ICandidatDao dao =null;
	public void setDao(ICandidatDao dao) {
		this.dao = dao;
		} 
	public boolean isSucces() {
		int score= dao.getScore();
		return (score>=SCORE_MIN);
	}
}
