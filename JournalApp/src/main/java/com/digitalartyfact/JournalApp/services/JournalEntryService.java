package com.digitalartyfact.JournalApp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.digitalartyfact.JournalApp.entities.JournalEntry;
import com.digitalartyfact.JournalApp.repository.JournalEntryRepository;
import com.digitalartyfact.JournalApp.repository.UserRepository;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalRepository;

    @Autowired
    private UserRepository userRepository;

    public List<JournalEntry> getAll() {
        return journalRepository.findAll();
    }

    public Optional<JournalEntry> getById(Long id) {
        return journalRepository.findById(id);
    }

    @Transactional
    public JournalEntry create(JournalEntry entry, String username) {
        var user = userRepository.findByUsername(username);

        if (user.isEmpty()) {
            throw new IllegalArgumentException("User not found");
        }

        var journal = new JournalEntry();
        journal.setTitle(entry.getTitle());
        journal.setContent(entry.getContent());
        journal.setUser(user.get());

        return journalRepository.save(journal);
    }

    public void delete(Long id) {
        journalRepository.deleteById(id);
    }

    public boolean update(Long id, JournalEntry data, String username) {
        var user = userRepository.findByUsername(username);

        if (user.isEmpty()) {
            return false;
        }

        var journal = journalRepository.findById(data.getId());

        if (journal.isEmpty() || journal.get().getId() != id || journal.get().getUser().getId() != user.get().getId()) {
            return false;
        }

        journal.get().setTitle(data.getTitle());
        journal.get().setContent(data.getContent());

        journalRepository.save(journal.get());

        return true;
    }

}
