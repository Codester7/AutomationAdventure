package tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import models.booking.request.AuthRequest;
import models.booking.response.AuthResponse;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseTest {

    private static String token;
    protected RequestSpecification requestSpecification;

    @BeforeClass
            public void SetUp(){
                requestSpecification = new RequestSpecBuilder()
                        .setBaseUri("https://restful-booker.herokuapp.com")
                        .setContentType(ContentType.JSON)
                        .log(LogDetail.ALL)
                        .build();
            }

            static String getBaseAuth(){
                if (token == null){
                AuthRequest authRequest = new AuthRequest("admin", "password123");
                    AuthResponse request1quest = given()
                            .baseUri("https://restful-booker.herokuapp.com")
                            .contentType("application/json")
                            .body(authRequest)
                            .when()
                            .post("/auth")
                            .then()
                            .statusCode(200)
                            .extract().as(AuthResponse.class);

                    token = request1quest.getToken();
            }
                return token;
            }
    }
// доделать delete after method