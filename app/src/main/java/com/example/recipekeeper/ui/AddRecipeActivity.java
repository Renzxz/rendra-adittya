package com.example.recipekeeper.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.recipekeeper.R;
import com.example.recipekeeper.data.model.Recipe;
import com.example.recipekeeper.databinding.ActivityAddRecipeBinding;
import com.example.recipekeeper.ui.viewmodel.RecipeViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class AddRecipeActivity extends AppCompatActivity {
    
    private ActivityAddRecipeBinding binding;
    private RecipeViewModel recipeViewModel;
    private FirebaseAuth auth;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddRecipeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Tambah Resep Baru");
        }
        
        auth = FirebaseAuth.getInstance();
        recipeViewModel = new ViewModelProvider(this).get(RecipeViewModel.class);
        
        setupCategorySpinner();
        
        binding.btnSaveRecipe.setOnClickListener(v -> saveRecipe());
    }
    
    private void setupCategorySpinner() {
        String[] categories = {
                "Pilih Kategori",
                "Makanan Pembuka",
                "Makanan Utama",
                "Makanan Penutup",
                "Minuman",
                "Camilan",
                "Sarapan"
        };
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(adapter);
    }
    
    private void saveRecipe() {
        String title = binding.etTitle.getText().toString().trim();
        String ingredients = binding.etIngredients.getText().toString().trim();
        String instructions = binding.etInstructions.getText().toString().trim();
        String category = binding.spinnerCategory.getSelectedItem().toString();
        String prepTime = binding.etPrepTime.getText().toString().trim();
        String servingsStr = binding.etServings.getText().toString().trim();
        
        if (validateInput(title, ingredients, instructions, category, prepTime, servingsStr)) {
            FirebaseUser currentUser = auth.getCurrentUser();
            if (currentUser == null) {
                Toast.makeText(this, "User tidak terautentikasi", Toast.LENGTH_SHORT).show();
                return;
            }
            
            int servings = Integer.parseInt(servingsStr);
            
            Recipe recipe = new Recipe(
                    title,
                    ingredients,
                    instructions,
                    category,
                    prepTime,
                    servings,
                    currentUser.getUid()
            );
            
            recipeViewModel.insertRecipe(recipe);
            Toast.makeText(this, "Resep berhasil ditambahkan", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
    
    private boolean validateInput(String title, String ingredients, String instructions,
                                   String category, String prepTime, String servings) {
        if (title.isEmpty()) {
            binding.etTitle.setError("Judul tidak boleh kosong");
            return false;
        }
        
        if (ingredients.isEmpty()) {
            binding.etIngredients.setError("Bahan-bahan tidak boleh kosong");
            return false;
        }
        
        if (instructions.isEmpty()) {
            binding.etInstructions.setError("Langkah-langkah tidak boleh kosong");
            return false;
        }
        
        if (category.equals("Pilih Kategori")) {
            Toast.makeText(this, "Pilih kategori resep", Toast.LENGTH_SHORT).show();
            return false;
        }
        
        if (prepTime.isEmpty()) {
            binding.etPrepTime.setError("Waktu persiapan tidak boleh kosong");
            return false;
        }
        
        if (servings.isEmpty()) {
            binding.etServings.setError("Jumlah porsi tidak boleh kosong");
            return false;
        }
        
        try {
            int servingsInt = Integer.parseInt(servings);
            if (servingsInt <= 0) {
                binding.etServings.setError("Jumlah porsi harus berupa angka positif");
                return false;
            }
        } catch (NumberFormatException e) {
            binding.etServings.setError("Jumlah porsi harus berupa angka");
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
