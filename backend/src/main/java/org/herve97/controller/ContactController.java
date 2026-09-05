package org.herve97.controller;

import org.herve97.model.Contact;
import org.herve97.service.ContactService;
import org.herve97.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    private final ContactService contactService;
    private final UtilisateurService utilisateurService;

    public ContactController(ContactService contactService, UtilisateurService utilisateurService) {
        this.contactService = contactService;
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    public List<Contact> all(){
        return contactService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> get(@PathVariable Long id){
        return contactService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
