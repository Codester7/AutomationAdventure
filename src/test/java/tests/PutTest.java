package tests;

import models.booking.request.AuthRequest;
import models.booking.request.BookingDateRequest;
import models.booking.request.BookingRequest;
import models.booking.response.AuthResponse;
import models.booking.response.BookingIdResponse;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PutTest {

    @Test(description = "Тест PUT запроса")
    public void TestPut() {
        BookingDateRequest postDateRequest = new BookingDateRequest("2026-05-01", "2026-05-10");
        BookingRequest postRequest = new BookingRequest("Walter", "White", 150, true, postDateRequest, "Lunch and breakfast");

// Выполняю POST чтобы данные для PUT были чистыми
        BookingIdResponse postResponse =
                given()
                        .baseUri("https://restful-booker.herokuapp.com")
                        .contentType("application/json")
                        .body(postRequest)
                        .log().all()
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract().as(BookingIdResponse.class);

        int bookingId = postResponse.getBookingid();
        System.out.println("Создана бронь с ID: " + bookingId);


        AuthRequest authRequest = new AuthRequest("admin", "password123");

//Получаю токен
        AuthResponse request1quest = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .log().all()
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract().as(AuthResponse.class);

        String token = request1quest.getToken();

        System.out.println("tvoi token " + token);


        BookingDateRequest putDataRequest = new BookingDateRequest("2027-05-01", "2028-05-10");
        BookingRequest putRequest = new BookingRequest("Jessie", "Pinkman", 210, true, putDataRequest, "Only Lunch");

        BookingIdResponse putResponse =
                given()
                        .baseUri("https://restful-booker.herokuapp.com")
                        .cookie("token",token)
                        .contentType("application/json")
                        .log().all()
                        .body(putRequest)
                        .when()
                        .put("/booking/" + bookingId)
                        .then()
                        .statusCode(201)
                        .extract().as(BookingIdResponse.class);

    }
}
