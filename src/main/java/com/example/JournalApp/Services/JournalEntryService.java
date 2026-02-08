package com.example.JournalApp.Services;

import com.example.JournalApp.Entities.JournalEntry;
import com.example.JournalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public List<JournalEntry> getAllEntry(){
        return journalEntryRepository.findAll();
    }

    public JournalEntry saveEntry(JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }

    public Optional<JournalEntry> getEntryById(ObjectId myId){
        return journalEntryRepository.findById(myId);
    }

    public void deleteEntry(ObjectId myId){
        journalEntryRepository.deleteById(myId);
    }
}

//Controller ---> Service ---> repository
/*basically the controller calls on the service and then the service will interact with repository
and then returns the data that we asked for*/