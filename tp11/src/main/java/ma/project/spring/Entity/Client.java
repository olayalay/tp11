package ma.project.spring.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Classe d'entité représentant un client dans le système bancaire
 * Cette classe est mappée à la table 'client' dans la base de données
 * 
 * @author MA Project
 * @version 2.0
 */
@Entity
@Data // Annotation Lombok pour générer les getters, setters, toString, equals et hashCode
@NoArgsConstructor // Annotation Lombok pour générer un constructeur sans arguments
@AllArgsConstructor // Annotation Lombok pour générer un constructeur avec tous les champs
public class Client {

    /**
     * Identifiant unique du client
     * Généré automatiquement en utilisant la stratégie d'identité de la base de données
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du client
     */
    private String nom;

    /**
     * Adresse e-mail du client
     */
    private String email;

    /**
     * Liste des comptes détenus par ce client
     * Relation un-à-plusieurs: Un client peut avoir plusieurs comptes
     * L'attribut 'mappedBy' indique que le champ 'client' dans l'entité Compte
     * gère la relation
     */
    @OneToMany(mappedBy = "client")
    private List<Compte> comptes;
}