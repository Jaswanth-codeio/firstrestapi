
package com.example.recipe;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.recipe.Recipe;
@RestController
public class RecipeController
{
  RecipeService service=new RecipeService();
  @GetMapping("/recipes")
  public ArrayList<Recipe> getRecipes()
  {
       return service.getRecipes();
  }
  @PostMapping("/recipes")
  public Recipe addRecipe(@RequestBody Recipe recipe)
  {
       return  service.addRecipe(recipe);
  }
  @GetMapping("/recipes/{recipeid}")
  public Recipe getRecipe(@PathVariable("recipeid") int recipeid)
  {
     return service.getRecipe(recipeid);
  }
  @PutMapping("/recipes/{recipeid}")
  public Recipe putRecipe(@PathVariable("recipeid") int recipeid,@RequestBody Recipe recipe)
  {
     return service.putRecipe(recipe,recipeid);
  }
  @DeleteMapping("/recipes/{recipeid}")
  public void deleteRecipe(@PathVariable("recipeid") int recipeid)
  {
         service.deleteRecipe(recipeid);
  }
}