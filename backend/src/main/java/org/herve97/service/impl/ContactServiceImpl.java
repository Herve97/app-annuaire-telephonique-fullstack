package org.herve97.service.impl;

import org.herve97.model.Contact;
import org.herve97.repository.ContactRepository;
import org.herve97.service.ContactService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return contactRepository.findById(id);
    }

    @Override
    public Contact create(Contact contact) {
        return contactRepository.save(contact);
    }

    @Override
    public Contact update(Long id, Contact contact) {
        contact.setId(id);
        return contactRepository.save(contact);
    }

    @Override
    public void delete(Long id) {
       contactRepository.deleteById(id);
    }

    @Override
    public List<Contact> searchByNom(String nom) {
        return contactRepository.findByNomContainingIgnoreCase(nom);
    }
}
