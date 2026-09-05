package org.herve97.service.impl;

import org.herve97.model.Utilisateur;
import org.herve97.repository.UtilisateurRepository;
import org.herve97.service.UtilisateurService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public List<Utilisateur> findAll() {
        return this.utilisateurRepository.findAll();
    }

    @Override
    public Optional<Utilisateur> findById(Long id) {
        return this.utilisateurRepository.findById(id);
    }

    @Override
    public Utilisateur create(Utilisateur utilisateur) {
        if(utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new IllegalArgumentException("Email déjà utilisé");
        }
        return this.utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur update(Long id, Utilisateur utilisateur) {
        utilisateur.setId(id);
        return utilisateurRepository.save(utilisateur);
    }

    @Override
    public void delete(Utilisateur utilisateur) {
       utilisateurRepository.deleteById(utilisateur.getId());
    }
}
