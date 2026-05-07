package com.keerthana.lostandfound;

public class LostFoundItem {

    private int id;
    private String postType;      // "Lost" or "Found"
    private String name;
    private String phone;
    private String description;
    private String date;
    private String location;
    private String category;      // Electronics, Pets, Wallets, etc.
    private String imagePath;     // path to image stored on device
    private String dateTimeStamp; // auto-generated when post is created

    // Constructor for creating a new item (no id yet)
    public LostFoundItem(String postType, String name, String phone,
                         String description, String date, String location,
                         String category, String imagePath, String dateTimeStamp) {
        this.postType = postType;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.date = date;
        this.location = location;
        this.category = category;
        this.imagePath = imagePath;
        this.dateTimeStamp = dateTimeStamp;
    }

    // Constructor for reading from DB (includes id)
    public LostFoundItem(int id, String postType, String name, String phone,
                         String description, String date, String location,
                         String category, String imagePath, String dateTimeStamp) {
        this.id = id;
        this.postType = postType;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.date = date;
        this.location = location;
        this.category = category;
        this.imagePath = imagePath;
        this.dateTimeStamp = dateTimeStamp;
    }

    // Getters
    public int getId() { return id; }
    public String getPostType() { return postType; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getLocation() { return location; }
    public String getCategory() { return category; }
    public String getImagePath() { return imagePath; }
    public String getDateTimeStamp() { return dateTimeStamp; }
}