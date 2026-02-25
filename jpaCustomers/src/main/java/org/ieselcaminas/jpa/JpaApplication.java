package org.ieselcaminas.jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.ieselcaminas.jpa.controller.CustomerController;
import org.ieselcaminas.jpa.repository.CustomerRepository;
import org.ieselcaminas.jpa.repository.NoteRepository;

@SpringBootApplication
public class JpaApplication implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final NoteRepository noteRepository;
    private final CustomerController customerController;

    public JpaApplication(CustomerRepository customerRepository,
                          NoteRepository noteRepository,
                          CustomerController customerController) {
        this.customerRepository = customerRepository;
        this.noteRepository = noteRepository;
        this.customerController = customerController;
    }

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // ejemplo: crear un cliente y listar todos
        this.customerController.createCustomer();
        this.customerRepository.findAll().forEach(System.out::println);
    }
}
