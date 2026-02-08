package com.example.JournalApp.Controllers;

import com.example.JournalApp.Entities.JournalEntry;
import com.example.JournalApp.Services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.JobHoldUntil;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalController {
    //no need of map as we are using a DB now

    /*Best practice of java says that the logic is not supposed to be in the controller,
    instead write the business logic in the services and then call all the services in the
    Controller class*/

    @Autowired
    private JournalEntryService journalEntryService;//dependency injection(a bean is injected)

    @GetMapping
    public List<JournalEntry> getAll(){
        return journalEntryService.getAllEntry();
    }

    @PostMapping("/addUser")
    public ResponseEntity<JournalEntry> CreateEntry(@RequestBody JournalEntry myEntry){
        //myEntry.setDate(LocalDateTime.now());
        try{
            journalEntryService.saveEntry(myEntry);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId){
        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(myId);
        if(journalEntry.isPresent())
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //delete
    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId){
        journalEntryService.deleteEntry(myId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    //In ResponseEntity<?>, the ? is a wildcard: “some type, but we’re not saying which.” So “response with a body of some type.”

    //Update
    @PutMapping("/id/{myId}")
    public JournalEntry updateJournalEntryById(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry){
        //the only thing the user is going to chage will be either "title","Content", since "date" and "id"
        //cannot be changed by anyone
        JournalEntry old = journalEntryService.getEntryById(myId).orElse(null);
        if(old != null){
            old.setTitle((newEntry.getTitle() != null && !newEntry.getTitle().equals(""))? newEntry.getTitle() : old.getTitle());
            old.setContent((newEntry.getContent() != null && !newEntry.getContent().equals(""))? newEntry.getContent() : old.getContent());
        }
        journalEntryService.saveEntry(old);
        return old;
        //return null;
    }
}
