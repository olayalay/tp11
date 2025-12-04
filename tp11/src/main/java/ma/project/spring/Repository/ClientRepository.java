package ma.project.spring.Repository;

import ma.project.spring.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de référentiel pour l'entité Client
 * Étend JpaRepository pour fournir les opérations CRUD sur les entités Client
 * 
 * Ce référentiel est automatiquement exposé comme un service web RESTful par
 * Spring Data REST
 * Point de terminaison par défaut: /clients
 * 
 * Les méthodes héritées incluent:
 * - save(Client entity) : Créer ou mettre à jour un client
 * - findById(Long id) : Chercher un client par ID
 * - findAll() : Obtenir tous les clients
 * - deleteById(Long id) : Supprimer un client par ID
 * - count() : Compter tous les clients
 * 
 * @author MA Project
 * @version 2.0
 */
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Des méthodes de requête personnalisées supplémentaires peuvent être définies ici si nécessaire
}
