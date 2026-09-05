package org.herve97.controller;

import org.herve97.dto.ContactDTO;
import org.herve97.model.Contact;
import org.herve97.model.Utilisateur;
import org.herve97.service.ContactService;
import org.herve97.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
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

    @GetMapping("/search")
    public List<Contact> search(@RequestParam String search){
        return contactService.searchByNom(search);
    }

    @PostMapping
    public ResponseEntity<Contact> create(@RequestBody ContactDTO contact){
        System.out.println("Contact body: " + contact);
        // 1) on retrouve l'utilisateur propriétaire du contact
        Utilisateur owner = utilisateurService
                .findById(contact.utilisateurId)
                .orElseThrow(()-> new IllegalArgumentException("Utilisateur introuvable"));
        // 2) Mapping du dto aux attributs JPA afin de l'enregistrer dans la base des données
        Contact newContact = new Contact();
        newContact.setUtilisateur(owner);
        newContact.setNom(contact.nom);
        newContact.setPrenom(contact.prenom);
        newContact.setTelephone(contact.telephone);
        newContact.setEmail(contact.email);
        newContact.setDirection(contact.direction);
        newContact.setBureau(contact.bureau);
        newContact.setPoste(contact.intitulePoste);

        Contact created = contactService.create(newContact);
        return ResponseEntity.created(URI.create("/api/contacts/"+created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Long id, @RequestBody ContactDTO contact){
        return contactService.findById(id)
                .map(existing ->{
                    existing.setNom(contact.nom);
                    existing.setPrenom(contact.prenom);
                    existing.setTelephone(contact.telephone);
                    existing.setEmail(contact.email);
                    existing.setDirection(contact.direction);
                    existing.setBureau(contact.bureau);
                    existing.setPoste(contact.intitulePoste);
                    // Possibilité de changer de propriétaire
                    if(contact.utilisateurId != null){
                      Utilisateur owner = utilisateurService
                              .findById(contact.utilisateurId)
                              .orElseThrow(()-> new IllegalArgumentException("Utilisateur introuvable"));
                      existing.setUtilisateur(owner);
                    }
                    return ResponseEntity.ok(contactService.update(id, existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(contactService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
