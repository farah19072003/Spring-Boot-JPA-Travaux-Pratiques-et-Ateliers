
package spring.jpa.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
@DiscriminatorValue("employe") 
public class Employe extends Personne {

    private int numero;
    private int nombreHeures;

    @ManyToOne
    private Stock stock;

    public Employe() {
        super();
    }

    public Employe(String nom, String prenom, int numero,
                   int nombreHeures, Stock stock) {
        super(nom, prenom);
        this.numero = numero;
        this.nombreHeures = nombreHeures;
        this.stock = stock;
    }

    public Employe(String nom, String prenom, int numero,
                   int nombreHeures) {
        super(nom, prenom);
        this.numero = numero;
        this.nombreHeures = nombreHeures;
    }

    public Employe(String nom, String prenom) {
        super(nom, prenom);
    }

    public Employe(String nom, String prenom, int numero) {
        super(nom, prenom);
        this.numero = numero;
    }

    public int getNombreHeures() {
        return nombreHeures;
    }

    public void setNombreHeures(int nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Employe [numero=" + numero
                + ", nombreHeures=" + nombreHeures
                + ", stock=" + stock + "]";
    }
}
