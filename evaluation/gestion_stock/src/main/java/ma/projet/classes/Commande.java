package ma.projet.classes;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entité Commande représentant une commande de produits dans le système de gestion de stock.
 * Chaque commande contient une ou plusieurs lignes de commande détaillant les produits commandés.
 */
@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    /** Liste des lignes détaillant les produits commandés */
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<LigneCommandeProduit> ligneCommandes = new ArrayList<>();

    public Commande() {
    }

    /**
     * Constructeur avec la date de commande.
     * @param date la date de création de la commande
     */
    public Commande(Date date) {
        this.date = date;
    }

    /**
     * Obtient l'identifiant unique de la commande.
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtient la date de la commande.
     */
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<LigneCommandeProduit> getLigneCommandes() {
        return ligneCommandes;
    }

    public void setLigneCommandes(List<LigneCommandeProduit> ligneCommandes) {
        this.ligneCommandes = ligneCommandes;
    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", date=" + date +
                '}';
    }
}