package com.example.recipekeeper.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.recipekeeper.data.model.Recipe;
import com.example.recipekeeper.data.repository.RecipeRepository;

import java.util.List;

public class RecipeViewModel extends AndroidViewModel {
    
    private RecipeRepository repository;
    
    public RecipeViewModel(@NonNull Application application) {
        super(application);
        repository = new RecipeRepository(application);
    }
    
    public LiveData<List<Recipe>> getAllRecipes(String userId) {
        return repository.getAllRecipes(userId);
    }
    
    public void insertRecipe(Recipe recipe) {
        repository.insertRecipe(recipe);
    }
    
    public void updateRecipe(Recipe recipe) {
        repository.updateRecipe(recipe);
    }
    
    public void deleteRecipe(Recipe recipe) {
        repository.deleteRecipe(recipe);
    }
    
    public void deleteAllRecipes(String userId) {
        repository.deleteAllRecipes(userId);
    }
    
    public void getRecipeById(int recipeId, RecipeRepository.OnRecipeLoadedCallback callback) {
        repository.getRecipeById(recipeId, callback);
    }
}
