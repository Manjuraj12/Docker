package auth;

import config.configManager;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class AuthManager {

    public static RequestSpecification applyAuth(
            RequestSpecification request) {

        String authType =
                configManager.get("auth.type");

        switch (authType.toLowerCase()) {

            case "none":
                return request;

            case "basic":
                return request.auth().preemptive()
                        .basic(
                                configManager.get("username"),
                                configManager.get("password")
                        );

            case "bearer":

                String token =
                        System.getenv("API_TOKEN");

                if (token == null || token.isBlank()) {
                    throw new RuntimeException(
                            "API_TOKEN environment variable missing"
                    );
                }

                return request.header(
                        "Authorization",
                        "Bearer " + token
                );

            default:
                throw new IllegalArgumentException(
                        "Unsupported authentication type: "
                                + authType
                );
        }
    }
}

