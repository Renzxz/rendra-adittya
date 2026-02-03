package com.example.recipekeeper.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.recipekeeper.data.model.Recipe;

import java.util.List;

@Dao
public interface RecipeDao {
    
    @Query("SELECT * FROM recipes WHERE userId = :userId ORDER BY createdAt DESC")
    LiveData<List<Recipe>> getAllRecipes(String userId);
    
    @Query("SELECT * FROM recipes WHERE id = :recipeId")
    Recipe getRecipeById(int recipeId);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertRecipe(Recipe recipe);
    
    @Update
    void updateRecipe(Recipe recipe);
    
    @Delete
    void deleteRecipe(Recipe recipe);
    
    @Query("DELETE FROM recipes WHERE userId = :userId")
    void deleteAllRecipes(String userId);
}
