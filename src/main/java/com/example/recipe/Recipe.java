package com.example.recipe;
import java.util.*;
public class Recipe
{
    private  int recipeId;
    private String recipeName;
    private String recipeType;
    private List<String> Ingredients;
    public Recipe(int recipeid,String recipename,String recipetype,List<String> ingredients)
    {
       this.recipeId=recipeid;
       this.recipeName=recipename;
       this.recipeType=recipetype;
       this.Ingredients=ingredients;
    }
    public void setrecipeId(int recipeid)
    {
        this.recipeId=recipeid;
    }
    public void setrecipeName(String recipename)
    {
        this.recipeName=recipename;
    }
    public void setrecipeType(String recipetype)
    {
        this.recipeType=recipetype;
    }
    public void setIngredients(List<String> ingredients)
    {
        this.Ingredients=ingredients;
    }
    public int getrecipeId()
    {
        return this.recipeId;
    }
    public String getrecipeName()
    {
        return this.recipeName;
    }
    public String getrecipeType()
    {
        return this.recipeType;
    }
    public List<String> getIngredients()
    {
        return this.Ingredients;
    }
}