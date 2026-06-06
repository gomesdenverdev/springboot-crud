package com.digitalartyfact.JournalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digitalartyfact.JournalApp.entities.JournalEntry;


@Repository
public interface JournalEntryRepository extends JpaRepository<JournalEntry, Long> {

}
