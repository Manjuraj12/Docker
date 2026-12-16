
package Test;

import Base.BaseTest;
import utilities.RetryAnalyzer;
import request.ResponseBuilder;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

public class RecipesTest extends BaseTest {

    // TC01: Get recipe successfully

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void getRecipeSuccessfully() {

        Response response =
                recipesService.getRecipe(1);

        response.then()
                .spec(ResponseBuilder.getResponseSpec())
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", not(emptyOrNullString()))
                .body("ingredients", not(empty()));
    }


    // TC02: Get all recipes

    @Test
    public void getAllRecipes() {

        Response response =
                recipesService.getAllRecipes();

        response.then()
                .statusCode(200)
                .body("recipes", not(empty()))
                .body("total", greaterThan(0));
    }


    // TC03: Search recipes

    @Test
    public void searchRecipesSuccessfully() {

        Response response =
                recipesService.searchRecipes("pizza");

        response.then()
                .statusCode(200)
                .body("recipes", not(empty()))
                .body("total", greaterThan(0));
    }


    // TC04: Search with invalid keyword

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void searchRecipesWithInvalidKeyword() {

        Response response =
                recipesService.searchRecipes("xyzabc123");

        response.then()
                .statusCode(200)
                .body("recipes", hasSize(0))
                .body("total", equalTo(0));
    }


    // TC05: Get recipe with invalid ID

    @Test
    public void getRecipeWithInvalidId() {

        Response response =
                recipesService.getRecipe(99999);

        response.then()
                .statusCode(404)
                .body("message",
                        equalTo("Recipe with id '99999' not found"));
    }
}
