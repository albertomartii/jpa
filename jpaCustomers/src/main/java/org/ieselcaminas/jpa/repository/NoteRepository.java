package org.ieselcaminas.jpa.repository;


import org.ieselcaminas.jpa.entity.Note;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface NoteRepository extends CrudRepository<Note, Long> {

    List<Note> getNotesByCustomerId(Long customerId);
}