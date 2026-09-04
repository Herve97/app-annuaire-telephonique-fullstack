package org.herve97.repository;

import org.herve97.model.Contact;
import org.herve97.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findByUtilisateur(Utilisateur utilisateur);
    List<Contact> findByNomContainingIgnoreCase(String nom);
}
