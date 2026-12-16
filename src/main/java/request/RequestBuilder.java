package request;

import auth.AuthManager;
import config.configManager;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class RequestBuilder {

    public static RequestSpecification getRequest() {

        RequestSpecification request =
                new RequestSpecBuilder()
                        .setBaseUri(
                                configManager.get("base.url")
                        )
                        .setContentType("application/json")
                        .setAccept("application/json")
                        .build();

        return AuthManager.applyAuth(given().spec(request))
                .log().ifValidationFails();
    }
}

