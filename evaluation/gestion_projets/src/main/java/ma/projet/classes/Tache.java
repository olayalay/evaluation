package ma.projet.classes;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Entité Tache représentant une tâche à effectuer dans un projet.
 * Chaque tâche appartient à un projet et peut être assignée à plusieurs employés.
 * Contient des informations sur les dates, le prix et les employés assignés.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@NamedQuery(name = "Tache.findByPrixSuperieur", query = "SELECT t FROM Tache t WHERE t.prix > :prix")
public class Tache {
    /**
     * Vérifie l'égalité basée sur l'ID de la tâche.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Tache))
            return false;
        Tache tache = (Tache) o;
        return getId() == tache.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Temporal(TemporalType.DATE)
    private Date dateFin;

    private double prix;

    @ManyToOne
    @JoinColumn(name = "projet_id")
    private Projet projet;

    /** Ensemble des employés assignés à cette tâche */
    @OneToMany(mappedBy = "tache", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Set<EmployeTache> employeTaches = new HashSet<>();
}