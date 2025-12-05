package ma.projet.app;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe principale de l'application de gestion de l'état civil.
 * Cette classe démontre les fonctionnalités de base : création de femmes et d'hommes,
 * enregistrement de mariages et affichage des données.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Initialisation des services métier
        FemmeService femmeService = new FemmeService();
        HommeService hommeService = new HommeService();
        MariageService mariageService = new MariageService();

        // Format de date utilisé dans l'application
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        // Création de 10 femmes avec des informations de base
        List<Femme> femmes = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Femme f = new Femme();
            f.setNom("NomF" + i);
            f.setPrenom("PrenomF" + i);
            f.setDateNaissance(df.parse("01/01/19" + (60 + i)));
            femmes.add(femmeService.save(f));
        }

        // Création de 5 hommes avec des informations de base
        List<Homme> hommes = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            Homme h = new Homme();
            h.setNom("NomH" + i);
            h.setPrenom("PrenomH" + i);
            h.setDateNaissance(df.parse("01/01/19" + (50 + i)));
            hommes.add(hommeService.save(h));
        }

        // Création d'unions matrimoniales avec détails (date et nombre d'enfants)
        Mariage m1 = new Mariage();
        m1.setHomme(hommes.get(0));
        m1.setFemme(femmes.get(0));
        m1.setDateDebut(df.parse("03/09/1990"));
        m1.setNbrEnfant(4);
        mariageService.save(m1);

        Mariage m2 = new Mariage();
        m2.setHomme(hommes.get(0));
        m2.setFemme(femmes.get(1));
        m2.setDateDebut(df.parse("03/09/1995"));
        m2.setNbrEnfant(2);
        mariageService.save(m2);

        // Affichage de la liste des femmes enregistrées
        System.out.println("Liste des femmes :");
        for (Femme f : femmes)
            System.out.println(f.getNom() + " " + f.getPrenom());

        // Affichage des mariages du premier homme avec détails complète
        System.out.println("Mariages de " + hommes.get(0).getNom() + " :");
        List<Mariage> mariages = hommeService.getMariagesWithDetails(hommes.get(0).getId());
        for (Mariage m : mariages) {
            System.out.println("Femme: " + m.getFemme().getNom() + " DateDebut: " + df.format(m.getDateDebut())
                    + " NbrEnfants: " + m.getNbrEnfant());
        }

        // Fermeture propre de la session Hibernate
        HibernateUtil.shutdown();
    }
}
