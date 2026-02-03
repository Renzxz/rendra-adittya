package com.example.recipekeeper.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.recipekeeper.R;
import com.example.recipekeeper.databinding.ActivityMainBinding;
import com.example.recipekeeper.ui.adapter.RecipeAdapter;
import com.example.recipekeeper.ui.viewmodel.RecipeViewModel;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {
    
    private ActivityMainBinding binding;
    private RecipeViewModel recipeViewModel;
    private RecipeAdapter recipeAdapter;
    private FirebaseAuth auth;
    private GoogleSignInClient googleSignInClient;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        setSupportActionBar(binding.toolbar);
        
        auth = FirebaseAuth.getInstance();
        
        // Configure Google Sign-In
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();
        googleSignInClient = GoogleSignIn.getClient(this, gso);
        
        // Check if user is logged in
        FirebaseUser currentUser = auth.getCurrentUser();
        if (currentUser == null) {
            navigateToLogin();
            return;
        }
        
        setupRecyclerView();
        setupViewModel(currentUser.getUid());
        
        binding.fabAddRecipe.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRecipeActivity.class);
            startActivity(intent);
        });
    }
    
    private void setupRecyclerView() {
        recipeAdapter = new RecipeAdapter(
                recipe -> {
                    Intent intent = new Intent(this, RecipeDetailActivity.class);
                    intent.putExtra("RECIPE_ID", recipe.getId());
                    startActivity(intent);
                },
                this::showDeleteConfirmation
        );
        
        binding.recyclerViewRecipes.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewRecipes.setAdapter(recipeAdapter);
    }
    
    private void setupViewModel(String userId) {
        recipeViewModel = new ViewModelProvider(this).get(RecipeViewModel.class);
        
        recipeViewModel.getAllRecipes(userId).observe(this, recipes -> {
            recipeAdapter.submitList(recipes);
            
            if (recipes.isEmpty()) {
                binding.tvEmptyState.setVisibility(View.VISIBLE);
                binding.recyclerViewRecipes.setVisibility(View.GONE);
            } else {
                binding.tvEmptyState.setVisibility(View.GONE);
                binding.recyclerViewRecipes.setVisibility(View.VISIBLE);
            }
        });
    }
    
    private void showDeleteConfirmation(com.example.recipekeeper.data.model.Recipe recipe) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Resep")
                .setMessage("Apakah Anda yakin ingin menghapus \"" + recipe.getTitle() + "\"?")
                .setPositiveButton("Hapus", (dialog, which) -> recipeViewModel.deleteRecipe(recipe))
                .setNegativeButton("Batal", null)
                .show();
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            showLogoutConfirmation();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    private void showLogoutConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Apakah Anda yakin ingin keluar?")
                .setPositiveButton("Ya", (dialog, which) -> logout())
                .setNegativeButton("Tidak", null)
                .show();
    }
    
    private void logout() {
        auth.signOut();
        googleSignInClient.signOut().addOnCompleteListener(task -> navigateToLogin());
    }
    
    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
