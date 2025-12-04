package ma.project.spring;

import ma.project.spring.Entity.Client;
import ma.project.spring.Entity.Compte;
import ma.project.spring.Entity.TypeCompte;
import ma.project.spring.Repository.ClientRepository;
import ma.project.spring.Repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

/**
 * Classe principale de l'application Spring Boot pour TP11 Spring Data REST
 * Cette application démontre l'utilisation de Spring Data REST pour exposer
 * les référentiels JPA comme points de terminaison RESTful
 * 
 * @author MA Project
 * @version 2.0
 */
@SpringBootApplication
public class Tp11SpringDataRestApplication {

    /**
     * Point d'entrée principal de l'application Spring Boot
     * 
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(Tp11SpringDataRestApplication.class, args);
    }

    /**
     * Bean CommandLineRunner qui initialise la base de données avec des données d'exemple
     * Cette méthode est exécutée automatiquement au démarrage de l'application
     * 
     * @param compteRepository  Référentiel pour gérer les entités Compte
     * @param clientRepository  Référentiel pour gérer les entités Client
     * @param restConfiguration Configuration pour Spring Data REST
     * @return CommandLineRunner qui remplit la base de données
     */
    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository,
            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            // Configurer REST pour exposer les IDs des entités Compte dans les réponses JSON
            restConfiguration.exposeIdsFor(Compte.class);

            // Créer et enregistrer deux clients
            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@gmail.com", null));
            Client c2 = clientRepository.save(new Client(null, "ALI", "ali@gmail.com", null));

            // Créer et enregistrer trois comptes avec des soldes aléatoires
            // Compte 1: Compte d'épargne pour le client Amal
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            // Compte 2: Compte courant pour le client Amal
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            // Compte 3: Compte d'épargne pour le client ALI
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            // Afficher tous les comptes enregistrés avec leurs IDs et soldes
            compteRepository.findAll().forEach(c -> {
                System.out.println(c.getId() + " " + c.getSolde());
            });
        };
    }
}