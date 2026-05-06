package com.example.asup;

public class Review {
    public String id, restaurantId, userId, text;
    public float rating;
    public long createdAt;
    public Review() {}
    public Review(String id, String restaurantId, String userId, String text, float rating, long createdAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.userId = userId;
        this.text = text;
        this.rating = rating;
        this.createdAt = createdAt;
    }
}
