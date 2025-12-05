package ma.projet.classes;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entité Categorie représentant une catégorie de produits dans le système de gestion de stock.
 * Chaque catégorie contient plusieurs produits.
 */
@Entity
public class Categorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private String libelle;

    /** Liste des produits appartenant à cette catégorie */
    @OneToMany(mappedBy = "categorie")
    private List<Produit> produits;

    public Categorie() {
    }

    /**
     * Constructeur avec paramètres.
     * @param code le code unique de la catégorie
     * @param libelle le libellé descriptif de la catégorie
     */
    public Categorie(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    /**
     * Obtient l'identifiant unique de la catégorie.
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtient le code de la catégorie.
     */
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }

    @Override
    public String toString() {
        return "Categorie{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", libelle='" + libelle + '\'' +
                '}';
    }
}