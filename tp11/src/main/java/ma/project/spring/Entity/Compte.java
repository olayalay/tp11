package ma.project.spring.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Classe d'entité représentant un compte bancaire dans le système
 * Cette classe est mappée à la table 'compte' dans la base de données
 * 
 * @author MA Project
 * @version 2.0
 */
@Entity
@Data // Annotation Lombok pour générer les getters, setters, toString, equals et hashCode
@NoArgsConstructor // Annotation Lombok pour générer un constructeur sans arguments
@AllArgsConstructor // Annotation Lombok pour générer un constructeur avec tous les champs
public class Compte {

    /**
     * Identifiant unique du compte
     * Généré automatiquement en utilisant la stratégie d'identité de la base de données
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Solde du compte
     * Représente le montant actuel d'argent dans le compte
     */
    private double solde;

    /**
     * Date de création du compte
     * Stockée comme un type DATE dans la base de données (sans information d'heure)
     */
    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    /**
     * Type de compte (COURANT ou EPARGNE)
     * Stocké comme une STRING dans la base de données (nom de l'énumération)
     */
    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    /**
     * The client who owns this account
     * Many-to-One relationship: Many accounts can belong to one client
     * Foreign key 'client_id' references the client table
     */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}