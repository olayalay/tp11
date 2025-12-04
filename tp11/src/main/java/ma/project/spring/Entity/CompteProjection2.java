package ma.project.spring.Entity;

import org.springframework.data.rest.core.config.Projection;

/**
 * Interface de projection pour l'entité Compte
 * Cette projection expose les champs solde et type du compte
 * Conçue pour les applications mobiles ou les réponses API légères
 * 
 * Utilisation: Ajouter ?projection=mobile au point de terminaison REST
 * 
 * @author MA Project
 * @version 2.0
 */
@Projection(name = "mobile", types = Compte.class)
public interface CompteProjection2 {

    /**
     * Récupère le solde du compte
     * 
     * @return Le solde du compte
     */
    double getSolde();

    /**
     * Récupère le type de compte
     * 
     * @return Le type du compte (COURANT ou EPARGNE)
     */
    TypeCompte getType();
}
