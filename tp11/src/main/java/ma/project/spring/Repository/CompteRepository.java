package ma.project.spring.Repository;

import ma.project.spring.Entity.Compte;
import ma.project.spring.Entity.TypeCompte;
import org.aspectj.apache.bcel.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

/**
 * Interface de référentiel pour l'entité Compte
 * Étend JpaRepository pour fournir les opérations CRUD sur les entités Compte
 * 
 * Ce référentiel est exposé comme un service web RESTful avec une
 * configuration personnalisée:
 * - Chemin de base: /comptes
 * - Nom de la ressource de collection: comptes
 * - Nom de la ressource d'élément: compte
 * 
 * Points de terminaison disponibles:
 * - GET /comptes : Obtenir tous les comptes
 * - GET /comptes/{id} : Obtenir un compte par ID
 * - POST /comptes : Créer un nouveau compte
 * - PUT /comptes/{id} : Mettre à jour un compte
 * - DELETE /comptes/{id} : Supprimer un compte
 * - GET /comptes/search/byType?t=COURANT : Rechercher les comptes par type
 * 
 * @author MA Project
 * @version 1.0
 */
@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {

    /**
     * Custom query method to find accounts by type
     * This method is exposed as a REST endpoint at: /comptes/search/byType
     * 
     * @param type The type of account to search for (COURANT or EPARGNE)
     * @return List of accounts matching the specified type
     * 
     *         Example usage: GET /comptes/search/byType?t=EPARGNE
     */
    @RestResource(path = "/byType")
    public List<Compte> findByType(@Param("t") TypeCompte type);
}
