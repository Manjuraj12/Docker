package Test;

import Base.BaseTest;

import io.restassured.response.Response;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RecipesTest extends BaseTest {

    // TC01: Get all recipes
    @Test
    public void getAllRecipes() {

        given()
                .log().all()

                .when()
                .get("/recipes")

                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(5000L))
                .body("recipes", not(empty()))
                .body("total", greaterThan(0))
                .body("recipes[0].id", notNullValue())
                .body("recipes[0].name", not(emptyString()));

    }


    // TC02: Get recipe by ID
    @Test
    public void getRecipeById() {

        given()

                .when()
                .get("/recipes/1")

                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Classic Margherita Pizza"))
                .body("cuisine", equalTo("Italian"))
                .body("ingredients", not(empty()))
                .body("rating", greaterThan(0.0f));

    }


    // TC03: Validate pagination
    @Test
    public void getRecipesWithPagination() {

        given()
                .queryParam("limit", 5)
                .queryParam("skip", 5)

                .when()
                .get("/recipes")

                .then()
                .log().all()
                .statusCode(200)
                .body("recipes.size()", equalTo(5))
                .body("limit", equalTo(5))
                .body("skip", equalTo(5))
                .body("total", greaterThan(5));

    }


    // TC04: Search recipes
    @Test
    public void searchRecipes() {

        given()
                .queryParam("q", "Pizza")

                .when()
                .get("/recipes/search")

                .then()
                .log().all()
                .statusCode(200)
                .body("recipes", not(empty()))
                .body("total", greaterThan(0))
                .body("recipes.name", everyItem(containsStringIgnoringCase("pizza")));

    }

}

