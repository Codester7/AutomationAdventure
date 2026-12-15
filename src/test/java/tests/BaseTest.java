package tests;

import apimethods.BookingApi;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import models.booking.request.AuthRequest;
import models.booking.response.AuthResponse;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static io.restassured.RestAssured.given;

public class BaseTest {

    private static String token;
    protected RequestSpecification requestSpecification;
    protected BookingApi bookingApi;
    protected Integer bookingId;

    @BeforeClass
    public void SetUp() {
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://restful-booker.herokuapp.com")
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
        bookingApi = new BookingApi(requestSpecification);
    }

    static String getBaseAuth() {
        if (token == null) {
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

    @AfterMethod
    public void cleanTestDatabyId(){
        if(bookingId != null){
            bookingApi.deleteBooking(getBaseAuth(), bookingId);
            bookingId = null;
        }
    }

}
