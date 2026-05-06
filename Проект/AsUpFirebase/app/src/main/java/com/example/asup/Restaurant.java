package com.example.asup;

public class Restaurant {
    public String id, name, description, photoUrl, address, phone, cuisine, menu, hours, priceRange, tags, city, status;
    public double rating;
    public int reviewsCount;

    public Restaurant() {}

    public Restaurant(String id, String name, String description, String photoUrl, String address, String phone,
                      String cuisine, String menu, String hours, String priceRange, String tags, String city, String status,
                      double rating, int reviewsCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.photoUrl = photoUrl;
        this.address = address;
        this.phone = phone;
        this.cuisine = cuisine;
        this.menu = menu;
        this.hours = hours;
        this.priceRange = priceRange;
        this.tags = tags;
        this.city = city;
        this.status = status;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
    }
}
