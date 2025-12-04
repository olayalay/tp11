package ma.project.spring.Entity;

import org.springframework.data.rest.core.config.Projection;

/**
 * Interface de projection pour l'entité Compte
 * Cette projection expose uniquement le champ solde (balance) du compte
 * Utile pour les réponses API REST lorsque seul le solde est nécessaire
 * 
 * Utilisation: Ajouter ?projection=solde au point de terminaison REST
 * 
 * @author MA Project
 * @version 2.0
 */
@Projection(name = "solde", types = Compte.class)
public interface CompteProjection1 {

    /**
     * Récupère le solde du compte
     * 
     * @return Le solde du compte
     */
    double getSolde();
}