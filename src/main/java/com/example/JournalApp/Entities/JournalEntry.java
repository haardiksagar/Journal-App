package com.example.JournalApp.Entities;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@JsonPropertyOrder({"id", "title", "content", "date"})//used to define the order of properties
// in the JSON representation of the object.
@Document (collection = "journal_entries")//mapping this class to a collection(Table)
@Data //lombok annotation to generate getters, setters, toString, equals, and hashCode methods automatically at compile time
public class JournalEntry {//if you don't mention the name of the collection than spring will serach
    // for name of the class as collections name, so it will search for "JournalEntry"
    @Id
    @JsonSerialize(using = ToStringSerializer.class)//this deserializer is necessary for
    //getting the id like "id": "69839d1f8f6f225f07ff55c9", or else it will look like
    /*
        {
        "id": {
            "timestamp": 1770233119,
            "date": "2026-02-04T19:25:19.000+00:00"
        },
        "title": "Night!!:)",
        "content": "Good Night..!",
        "date": null
    },
    */
    private ObjectId id;

    private String title;

    private String content;

    @CreatedDate  // set automatically by Spring when the document is first saved
    private LocalDateTime date;

//    public ObjectId getId() {
//        return id;
//    }
//
//    public void setId(ObjectId id) {
//        this.id = id;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
//
//    public LocalDateTime getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDateTime date) {
//        this.date = date;
//    }
}

