package com.digitalartyfact.JournalApp.controllers;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.digitalartyfact.JournalApp.entities.JournalEntry;
import com.digitalartyfact.JournalApp.services.JournalEntryService;
import com.digitalartyfact.JournalApp.services.UserService;

@RestController
@RequestMapping("/journals")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping({ "/username/{username}" })
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String username) {
        var user = userService.getByUsername(username);

        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var journalEntries = user.get().getJournalEntries();

        return ResponseEntity.ok(journalEntries);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable long id) {
        var journalEntry = journalEntryService.getById(id);

        if (journalEntry.isPresent()) {
            return ResponseEntity.ok(journalEntry.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("{username}")
    public ResponseEntity<JournalEntry> create(@PathVariable String username, @RequestBody JournalEntry entry) {
        var createdEntry = journalEntryService.create(entry, username);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdEntry);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        journalEntryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/username/{username}")
    public ResponseEntity<Void> update(@PathVariable String username, @PathVariable long id, @RequestBody JournalEntry data) {
        var result = journalEntryService.update(id, data, username);

        if (result) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }
}
