package com.example.recipekeeper.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recipes")
public class Recipe {
    
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String title;
    private String ingredients;
    private String instructions;
    private String category;
    private String prepTime;
    private int servings;
    private String userId;
    private long createdAt;
    
    public Recipe(String title, String ingredients, String instructions, 
                  String category, String prepTime, int servings, String userId) {
        this.title = title;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.category = category;
        this.prepTime = prepTime;
        this.servings = servings;
        this.userId = userId;
        this.createdAt = System.currentTimeMillis();
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getIngredients() {
        return ingredients;
    }
    
    public String getInstructions() {
        return instructions;
    }
    
    public String getCategory() {
        return category;
    }
    
    public String getPrepTime() {
        return prepTime;
    }
    
    public int getServings() {
        return servings;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public long getCreatedAt() {
        return createdAt;
    }
    
    // Setters
    public void setId(int id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }
    
    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setPrepTime(String prepTime) {
        this.prepTime = prepTime;
    }
    
    public void setServings(int servings) {
        this.servings = servings;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
}
