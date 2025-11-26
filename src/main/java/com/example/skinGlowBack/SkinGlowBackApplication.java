package com.example.skinGlowBack;

import com.example.skinGlowBack.entity.*;
import com.example.skinGlowBack.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class SkinGlowBackApplication implements CommandLineRunner {

    @Autowired
    private ArticleRepo articleRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ConseilRepo conseilRepo;

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private VisiteurRepo visiteurRepo;

    // Si tu crées une entité Categorie
    @Autowired
    private CategorieRepository categorieRepo;

    public static void main(String[] args) {
        SpringApplication.run(SkinGlowBackApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // 🔹 Nettoyer toutes les anciennes données
        articleRepo.deleteAll();
        userRepo.deleteAll();
        conseilRepo.deleteAll();
        adminRepo.deleteAll();
        visiteurRepo.deleteAll();
        if (categorieRepo != null) categorieRepo.deleteAll();

        // 🔹 Ajouter des conseils
        conseilRepo.saveAll(Arrays.asList(
                new Conseil(null, "Hydratation quotidienne", "Buvez beaucoup d’eau et utilisez une crème adaptée.", "Peau sèche", "hydratation.jpg"),
                new Conseil(null, "Nettoyage doux", "Utilisez un nettoyant sans savon pour préserver le film hydrolipidique.", "Peau sensible", "nettoyage.jpg"),
                new Conseil(null, "Protection solaire", "Appliquez une crème solaire même en hiver.", "Toutes peaux", "solaire.jpg")
        ));

        // 🔹 Ajouter des catégories (si tu crées une entité)
        if (categorieRepo != null) {
            categorieRepo.saveAll(Arrays.asList(
                    new Categorie(null, "Visage"),
                    new Categorie(null, "Corps"),
                    new Categorie(null, "Cheveux")
            ));
        }

        // 🔹 Ajouter des articles
        Article a1 = new Article(null, "Crème hydratante", 19.9, 0);
        Article a2 = new Article(null, "Sérum éclat", 25.5, 0);
        Article a3 = new Article(null, "Masque purifiant", 15.0, 0);

        articleRepo.saveAll(Arrays.asList(a1, a2, a3));

        // 🔹 Ajouter des utilisateurs
        User u1 = new User("Fatma Hssini", "fatma@gmail.com", "1234", "23564897");
        User u2 = new User("Ali Ben Salah", "ali@gmail.com", "azerty", "24578963");
        User u3 = new User("Sarra Trabelsi", "sarra@gmail.com", "pass123", "98652347");
        userRepo.saveAll(Arrays.asList(u1, u2, u3));

        // 🔹 Ajouter des admins
        Admin admin1 = new Admin(null, "Admin Principal", "admin@skinglow.com", "admin123");
        Admin admin2 = new Admin(null, "Gestionnaire Beauté", "beaute@skinglow.com", "beaute2025");
        adminRepo.saveAll(Arrays.asList(admin1, admin2));

        // 🔹 Ajouter des visiteurs (exemple)
        Visiteur v1 = new Visiteur(null, "Visiteur 1", "visiteur1@gmail.com", "Message test 1");
        Visiteur v2 = new Visiteur(null, "Visiteur 2", "visiteur2@gmail.com", "Message test 2");
        visiteurRepo.saveAll(Arrays.asList(v1, v2));

        System.out.println("✅ Données initiales ajoutées dans MongoDB !");
    }
}
