package com.example.recipekeeper.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.recipekeeper.data.model.Recipe;
import com.example.recipekeeper.databinding.ActivityRecipeDetailBinding;
import com.example.recipekeeper.ui.viewmodel.RecipeViewModel;

public class RecipeDetailActivity extends AppCompatActivity {
    
    private ActivityRecipeDetailBinding binding;
    private RecipeViewModel recipeViewModel;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecipeDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        recipeViewModel = new ViewModelProvider(this).get(RecipeViewModel.class);
        
        int recipeId = getIntent().getIntExtra("RECIPE_ID", -1);
        if (recipeId != -1) {
            loadRecipeDetails(recipeId);
        } else {
            finish();
        }
    }
    
    private void loadRecipeDetails(int recipeId) {
        recipeViewModel.getRecipeById(recipeId, recipe -> {
            if (recipe != null) {
                runOnUiThread(() -> displayRecipe(recipe));
            }
        });
    }
    
    private void displayRecipe(Recipe recipe) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(recipe.getTitle());
        }
        
        binding.tvTitleDetail.setText(recipe.getTitle());
        binding.tvCategoryDetail.setText("Kategori: " + recipe.getCategory());
        binding.tvPrepTimeDetail.setText("Waktu Persiapan: " + recipe.getPrepTime());
        binding.tvServingsDetail.setText("Porsi: " + recipe.getServings() + " orang");
        binding.tvIngredientsDetail.setText(recipe.getIngredients());
        binding.tvInstructionsDetail.setText(recipe.getInstructions());
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
