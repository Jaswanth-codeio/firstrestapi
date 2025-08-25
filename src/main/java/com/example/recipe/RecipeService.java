package com.example.recipe;

import com.example.recipe.RecipeRepository;
import com.example.recipe.Recipe;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.*;

// Don't modify the below code

public class RecipeService implements RecipeRepository {

        private static HashMap<Integer, Recipe> recipeBook = new HashMap<>();

        public RecipeService() {
                recipeBook.put(1,
                                new Recipe(1, "Pasta", "veg",
                                                Arrays.asList("pasta", "tomatoes", "olive oil", "garlic", "basil")));
                recipeBook.put(2, new Recipe(2, "Chicken Curry", "non-veg",
                                Arrays.asList("chicken", "onion", "tomato", "ginger", "garlic", "spices")));
                recipeBook.put(3, new Recipe(3, "Sushi", "non-veg",
                                Arrays.asList("sushi rice", "tuna fish", "seaweed", "wasabi", "ginger")));
                recipeBook.put(4, new Recipe(4, "Mushroom Risotto", "veg",
                                Arrays.asList("rice", "mushrooms", "onion", "garlic", "butter", "parmesan")));
                recipeBook.put(5, new Recipe(5, "Fish and Chips", "non-veg",
                                Arrays.asList("fish", "potatoes", "flour", "oil", "spices")));
        }

        // Don't modify the above code

        // Write your code here
        int noOfRecipes=6;
        @Override
        public ArrayList<Recipe> getRecipes()
        {
                return new ArrayList<>(recipeBook.values());
        }
        @Override
        public Recipe getRecipe(int recipeid)
        {
                Recipe recipe=recipeBook.get(recipeid);
                if(recipe==null)
                {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
                return recipe;
        }
        @Override
        public Recipe addRecipe(Recipe recipe)
        {
                recipe.setrecipeId(noOfRecipes);
                recipeBook.put(noOfRecipes,recipe);
                noOfRecipes++;
                return recipe;
        }
        @Override
        public Recipe putRecipe(Recipe recipe,int recipeid)
        {
               Recipe exrecipe=recipeBook.get(recipeid);
               if(exrecipe==null)
               {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND);
               }
               if(recipe.getrecipeId()!=0)
               {
                exrecipe.setrecipeId(recipe.getrecipeId());
               }
               if(recipe.getrecipeName()!=null)
               {
                exrecipe.setrecipeName(recipe.getrecipeName());
               }
               if(recipe.getrecipeType()!=null)
               {
                exrecipe.setrecipeType(recipe.getrecipeType());
               }
               if(recipe.getIngredients()!=null)
               {
                exrecipe.setIngredients(recipe.getIngredients());
               }
               return exrecipe;
        }
        @Override
        public void deleteRecipe(int recipeid)
        {
                Recipe recipe=recipeBook.get(recipeid);
                if(recipe==null)
                {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
                recipeBook.remove(recipeid);
                throw new ResponseStatusException(HttpStatus.NO_CONTENT);
        }
}