
package services;

import request.RequestBuilder;
import io.restassured.response.Response;

public class RecipesService {

    public Response getRecipe(int id) {

        return RequestBuilder.getRequest()
                .get("/recipes/" + id);
    }

    public Response getAllRecipes() {

        return RequestBuilder.getRequest()
                .get("/recipes");
    }

    public Response searchRecipes(String keyword) {

        return RequestBuilder.getRequest()
                .queryParam("q", keyword)
                .get("/recipes/search");
    }
}
