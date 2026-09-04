package org.herve97.controller;

import org.herve97.model.Utilisateur;
import org.herve97.repository.UtilisateurRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final UtilisateurRepository utilisateurRepository;
    public TestController(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @GetMapping("/api/test")
    public String testDatabase(){
        Utilisateur utilisateur = new Utilisateur("diams", "coder@test.cd", "12345678");
        utilisateurRepository.save(utilisateur);
        return "✅ Utilisateur créer avec un ID: " +utilisateur.getId();
    }
}
