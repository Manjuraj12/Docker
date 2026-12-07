
package Test;

import Base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RecipesNegativeTest extends BaseTest {

    // TC01: Get recipe with invalid ID
    @Test
    public void getRecipeWithInvalidId() {

        given()

                .when()
                .get("/recipes/99999")

                .then()
                .statusCode(404)
                .body("message", equalTo("Recipe with id '99999' not found"));

    }


    // TC02: Get recipe with negative ID
    @Test
    public void getRecipeWithNegativeId() {

        given()

                .when()
                .get("/recipes/-1")

                .then()
                .statusCode(404);

    }


    // TC03: Search recipes with a non-existing keyword
    @Test
    public void searchRecipesWithInvalidKeyword() {

        given()
                .queryParam("q", "xyzabc123")

                .when()
                .get("/recipes/search")

                .then()
                .statusCode(200)
                .body("recipes", hasSize(0))
                .body("total", equalTo(0));

    }


    // TC04: Request recipes with limit zero
    @Test
    public void getRecipesWithZeroLimit() {

        given()
                .queryParam("limit", 0)

                .when()
                .get("/recipes")

                .then()
                .statusCode(200)
                .body("recipes", hasSize(1))
                .body("limit", equalTo(0));

    }


    // TC05: Request recipes with skip beyond available records
    @Test
    public void getRecipesWithLargeSkip() {

        given()
                .queryParam("skip", 10000)
                .queryParam("limit", 10)

                .when()
                .get("/recipes")

                .then()
                .statusCode(200)
                .body("recipes", hasSize(0))
                .body("total", greaterThan(0))
                .body("skip", equalTo(10000));

    }

}
