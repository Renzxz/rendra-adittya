package com.example.recipekeeper.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipekeeper.data.model.Recipe;
import com.example.recipekeeper.databinding.ItemRecipeBinding;

public class RecipeAdapter extends ListAdapter<Recipe, RecipeAdapter.RecipeViewHolder> {
    
    private OnItemClickListener onItemClickListener;
    private OnDeleteClickListener onDeleteClickListener;
    
    public interface OnItemClickListener {
        void onItemClick(Recipe recipe);
    }
    
    public interface OnDeleteClickListener {
        void onDeleteClick(Recipe recipe);
    }
    
    public RecipeAdapter(OnItemClickListener itemClickListener, 
                        OnDeleteClickListener deleteClickListener) {
        super(new RecipeDiffCallback());
        this.onItemClickListener = itemClickListener;
        this.onDeleteClickListener = deleteClickListener;
    }
    
    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRecipeBinding binding = ItemRecipeBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new RecipeViewHolder(binding);
    }
    
    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        holder.bind(getItem(position));
    }
    
    class RecipeViewHolder extends RecyclerView.ViewHolder {
        private ItemRecipeBinding binding;
        
        RecipeViewHolder(ItemRecipeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
        
        void bind(Recipe recipe) {
            binding.tvRecipeTitle.setText(recipe.getTitle());
            binding.tvRecipeCategory.setText(recipe.getCategory());
            binding.tvRecipePrepTime.setText("⏱ " + recipe.getPrepTime());
            binding.tvRecipeServings.setText("👥 " + recipe.getServings() + " porsi");
            
            binding.getRoot().setOnClickListener(v -> {
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(recipe);
                }
            });
            
            binding.btnDeleteRecipe.setOnClickListener(v -> {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(recipe);
                }
            });
        }
    }
    
    static class RecipeDiffCallback extends DiffUtil.ItemCallback<Recipe> {
        @Override
        public boolean areItemsTheSame(@NonNull Recipe oldItem, @NonNull Recipe newItem) {
            return oldItem.getId() == newItem.getId();
        }
        
        @Override
        public boolean areContentsTheSame(@NonNull Recipe oldItem, @NonNull Recipe newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) &&
                   oldItem.getCategory().equals(newItem.getCategory()) &&
                   oldItem.getPrepTime().equals(newItem.getPrepTime()) &&
                   oldItem.getServings() == newItem.getServings();
        }
    }
}
