package ma.projet.beans;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Femme représentant une femme dans le système de gestion de l'état civil.
 * Hérite de la classe abstraite Personne et gère ses mariages.
 * 
 * Relation: Une femme peut avoir plusieurs mariages dans sa vie.
 */
@Entity
@Table(name = "femme")
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mariage> mariages = new ArrayList<>();

    /**
     * Obtient la liste de tous les mariages de cette femme.
     */
    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    /**
     * Ajoute un mariage à la liste des mariages de cette femme.
     * @param m le mariage à ajouter
     */
    public void addMariage(Mariage m) {
        mariages.add(m);
        m.setFemme(this);
    }

    /**
     * Retire un mariage de la liste des mariages de cette femme.
     * @param m le mariage à retirer
     */
    public void removeMariage(Mariage m) {
        mariages.remove(m);
        m.setFemme(null);
    }
}