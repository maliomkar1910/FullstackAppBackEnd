package com.Practice.FullstackApp.Entity;
import jakarta.persistence.*;

@Entity 
public class Message {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String content;

    // ** ---> NEW FIELDS ADDED HERE <--- **
    private String name;
    private String address;
    private String mobileNumber;
    // ** -------------------------------- **

    public Message() {}

    // ** ---> CONSTRUCTOR UPDATED <--- **
    public Message(String content, String name, String address, String mobileNumber) {
        this.content = content;
        this.name = name;
        this.address = address;
        this.mobileNumber = mobileNumber;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    // ** ---> NEW GETTERS AND SETTERS <--- **
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    // ** -------------------------------- **
}

