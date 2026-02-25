package org.ieselcaminas.jpa.controller;

import org.ieselcaminas.jpa.entity.Customer;
import org.ieselcaminas.jpa.repository.CustomerRepository;
import org.ieselcaminas.jpa.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Scanner;

/**
 En una aplicación, el controlador es quien guía las peticiones del cliente al método apropiado.
 A continuación se muestra un ejemplo de controlador web
 @RestController
 @RequestMapping("/notes")
 public class NoteController {

 private final NoteService noteService;

 public NoteController(NoteService noteService) {
 this.noteService = noteService;
 }
 // Este controlador se activaría cuando en cliente visitase la url `notes/customer/{id}`,
 // donde `id` es una parte variable de la url. Por ejemplo, `notes/customer/5` devolvería
 // todas las notas del cliente con ID = 5
 @GetMapping("/customer/{id}")
 public List<Note> getNotes(@PathVariable Long id) {
 return noteService.getNotesByCustomer(id);
 }
 }
 */
@Component
public class CustomerController {

    private final CustomerService customerService;
    public CustomerController(CustomerService customerService){
        this.customerService = customerService;

    }
    public void createCustomer(){
        String firstName, lastName;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer's first name:");
        firstName = sc.nextLine();
        System.out.println("Enter customer's last name:");
        lastName = sc.nextLine();
        this.customerService.createCustomer(firstName, lastName);
    }
}
