package com.example.recipekeeper.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.recipekeeper.data.dao.RecipeDao;
import com.example.recipekeeper.data.database.RecipeDatabase;
import com.example.recipekeeper.data.model.Recipe;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecipeRepository {
    
    private RecipeDao recipeDao;
    private ExecutorService executorService;
    
    public RecipeRepository(Application application) {
        RecipeDatabase database = RecipeDatabase.getInstance(application);
        recipeDao = database.recipeDao();
        executorService = Executors.newSingleThreadExecutor();
    }
    
    public LiveData<List<Recipe>> getAllRecipes(String userId) {
        return recipeDao.getAllRecipes(userId);
    }
    
    public void getRecipeById(int recipeId, OnRecipeLoadedCallback callback) {
        executorService.execute(() -> {
            Recipe recipe = recipeDao.getRecipeById(recipeId);
            callback.onRecipeLoaded(recipe);
        });
    }
    
    public void insertRecipe(Recipe recipe) {
        executorService.execute(() -> recipeDao.insertRecipe(recipe));
    }
    
    public void updateRecipe(Recipe recipe) {
        executorService.execute(() -> recipeDao.updateRecipe(recipe));
    }
    
    public void deleteRecipe(Recipe recipe) {
        executorService.execute(() -> recipeDao.deleteRecipe(recipe));
    }
    
    public void deleteAllRecipes(String userId) {
        executorService.execute(() -> recipeDao.deleteAllRecipes(userId));
    }
    
    public interface OnRecipeLoadedCallback {
        void onRecipeLoaded(Recipe recipe);
    }
}
