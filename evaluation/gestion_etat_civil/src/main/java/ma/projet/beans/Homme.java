package ma.projet.beans;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Homme représentant un homme dans le système de gestion de l'état civil.
 * Hérite de la classe abstraite Personne et gère ses mariages.
 * 
 * Relation: Un homme peut avoir plusieurs mariages dans sa vie.
 */
@Entity
@Table(name = "homme")
public class Homme extends Personne {

    @OneToMany(mappedBy = "homme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mariage> mariages = new ArrayList<>();

    /**
     * Obtient la liste de tous les mariages de cet homme.
     */
    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    /**
     * Ajoute un mariage à la liste des mariages de cet homme.
     * @param m le mariage à ajouter
     */
    public void addMariage(Mariage m) {
        mariages.add(m);
        m.setHomme(this);
    }

    /**
     * Retire un mariage de la liste des mariages de cet homme.
     * @param m le mariage à retirer
     */
    public void removeMariage(Mariage m) {
        mariages.remove(m);
        m.setHomme(null);
    }
}