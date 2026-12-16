package services;

import io.restassured.response.Response;
import request.RequestBuilder;

public class ProductService {



    public Response getProduct()
    {
        return RequestBuilder.getRequest().get("/products");
    }

}
