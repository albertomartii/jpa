package org.ieselcaminas.jpa.service;

import org.ieselcaminas.jpa.entity.Customer;
import org.ieselcaminas.jpa.entity.Note;
import org.ieselcaminas.jpa.repository.CustomerRepository;
import org.ieselcaminas.jpa.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final NoteRepository noteRepository;

    public CustomerService(CustomerRepository customerRepository,
                           NoteRepository noteRepository) {
        this.customerRepository = customerRepository;
        this.noteRepository = noteRepository;
    }

    // Crear cliente
    public Customer createCustomer(String firstName, String lastName) {
        return customerRepository.save(new Customer(firstName, lastName));
    }

    // Añadir nota a un cliente
    public Note addNote(Long customerId, String content) {
        Optional<Customer> customer = customerRepository.findById(customerId); // clave
        Customer c = customer.orElseThrow();
        return new Note(content, c);

    }

    // Obtener notas de un cliente
    public List<Note> getNotes(Long customerId) {
        return noteRepository.getNotesByCustomerId(customerId);
    }


    // Obtener cliente
    public Customer getCustomer(Long id) {
        return customerRepository.findById(id).orElseThrow();
    }
}

