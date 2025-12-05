package ma.projet.classes;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Entité Employe représentant un employé dans le système de gestion des projets.
 * Un employé peut être affecté à plusieurs tâches et peut gérer des projets en tant que chef de projet.
 * Utilise Lombok pour la génération automatique de getters/setters.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employe {
    /**
     * Vérifie l'égalité basée sur l'ID de l'employé.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Employe))
            return false;
        Employe employe = (Employe) o;
        return getId() == employe.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String prenom;
    private String telephone;

    /** Liste des projets gérés par cet employé en tant que chef de projet */
    @OneToMany(mappedBy = "chefProjet", fetch = FetchType.EAGER)
    private List<Projet> projetsGeres;

    /** Ensemble des tâches assignées à cet employé */
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Set<EmployeTache> employeTaches = new HashSet<>();
}