package com.example.recipe;
import java.util.*;
public interface RecipeRepository
{
    ArrayList<Recipe> getRecipes();
    Recipe addRecipe(Recipe recipe);
    Recipe getRecipe( int recipeid);
    Recipe putRecipe(Recipe recipe,int recipeid);
    void deleteRecipe(int recipeid);
}