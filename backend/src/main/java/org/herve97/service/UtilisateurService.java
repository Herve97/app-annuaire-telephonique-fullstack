package org.herve97.service;

import org.herve97.model.Utilisateur;

import java.util.List;
import java.util.Optional;

public interface UtilisateurService {
    List<Utilisateur>  findAll();

    Optional<Utilisateur> findById(Long id);

    Utilisateur create(Utilisateur utilisateur);

    Utilisateur update(Long id, Utilisateur utilisateur);

    void delete(Utilisateur utilisateur);
}
