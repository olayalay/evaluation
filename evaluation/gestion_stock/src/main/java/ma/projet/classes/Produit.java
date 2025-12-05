package ma.projet.classes;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entité Produit représentant un article dans le catalogue d'inventaire.
 * Chaque produit appartient à une catégorie et peut être commandé via des lignes de commande.
 */
@Entity
@NamedQuery(name = "Produit.findByPriceGreaterThan", query = "SELECT p FROM Produit p WHERE p.prix > :prix")
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String reference;
    private float prix;

    @ManyToOne
    private Categorie categorie;

    /** Liste des lignes de commande contenant ce produit */
    @OneToMany(mappedBy = "produit")
    private List<LigneCommandeProduit> ligneCommandes;

    public Produit() {
    }

    /**
     * Constructeur avec paramètres.
     * @param reference la référence unique du produit
     * @param prix le prix unitaire du produit
     */
    public Produit(String reference, float prix) {
        this.reference = reference;
        this.prix = prix;
    }

    /**
     * Obtient l'identifiant unique du produit.
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtient la référence du produit.
     */
    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    /**
     * Obtient le prix unitaire du produit.
     */
    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public List<LigneCommandeProduit> getLigneCommandes() {
        return ligneCommandes;
    }

    public void setLigneCommandes(List<LigneCommandeProduit> ligneCommandes) {
        this.ligneCommandes = ligneCommandes;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", prix=" + prix +
                '}';
    }
}