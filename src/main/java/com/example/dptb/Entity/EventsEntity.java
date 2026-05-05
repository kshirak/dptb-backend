package com.example.dptb.Entity;
import java.util.Date;
import java.sql.Time;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;


@Entity
@Table(name = "events")
public class EventsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @JsonProperty("eventType")
    private String Event_type;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;
    @JsonFormat(pattern = "HH:mm:ss")
    private Time time;
    @JsonProperty("addedBy")
    private String Added_by;
    private int capacity;

    public EventsEntity() {
    }

    public EventsEntity(String name, String event_type, Date date, Time time, String added_by, int capacity) {
        this.name = name;
        Event_type = event_type;
        this.date = date;
        this.time = time;
        Added_by = added_by;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getEvent_type() {
        return Event_type;
    }
    public void setEvent_type(String event_type) {
        Event_type = event_type;
    }

    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    public Time getTime() {
        return time;
    }
    public void setTime(Time time) {
        this.time = time;
    }

    public String getAdded_by() {
        return Added_by;
    }
    public void setAdded_by(String added_by) {
        Added_by = added_by;
    }

    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }


}
