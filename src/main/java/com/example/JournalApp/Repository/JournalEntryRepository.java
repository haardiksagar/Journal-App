package com.example.JournalApp.Repository;

import com.example.JournalApp.Entities.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

//<JournalEntry, String> ---> First entry is the one on which we want to perform the operation.
//The second one is the ID.
@Repository
public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {

}
