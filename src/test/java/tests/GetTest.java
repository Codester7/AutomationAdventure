package tests;

import io.restassured.RestAssured;
import models.booking.request.AuthRequest;
import models.booking.request.BookingRequest;
import models.booking.request.BookingDateRequest;
import models.booking.response.AuthResponse;
import models.booking.response.BookingIdResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;


public class GetTest {

    @Test(description = "Тест GET запроса")
    public void TestGet() {
        BookingDateRequest dateRequest = new BookingDateRequest("2026-05-01", "2026-05-10");
        BookingRequest request = new BookingRequest("Walter", "White", 150, true, dateRequest, "Lunch and breakfast");

// Выполняю POST чтобы данные для GET были чистыми
        BookingIdResponse response =
                given()
                        .baseUri("https://restful-booker.herokuapp.com")
                        .contentType("application/json")
                        .body(request)
                        .log().all()
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract().as(BookingIdResponse.class);

        int bookingId = response.getBookingid();
        System.out.println("Создана бронь с ID: " + bookingId);

// Выполняю GET
        BookingRequest bookingGetResult =
                given()
                        .contentType("application/json")
                        .log().all()
                        .when()
                        .get("/booking/" + bookingId)
                        .then()
                        .statusCode(200)
                        .extract().as(BookingRequest.class);

        Assert.assertEquals(bookingGetResult.getFirstname(), request.getFirstname());
        Assert.assertEquals(bookingGetResult.getLastname(), request.getLastname());
        Assert.assertEquals(bookingGetResult.getTotalprice(), request.getTotalprice());
        Assert.assertEquals(bookingGetResult.getDepositpaid(), request.getDepositpaid());
        Assert.assertEquals(bookingGetResult.getBookingdates().getCheckin(), request.getBookingdates().getCheckin());
        Assert.assertEquals(bookingGetResult.getBookingdates().getCheckout(), request.getBookingdates().getCheckout());
        Assert.assertEquals(bookingGetResult.getAdditionalneeds(), request.getAdditionalneeds());

    }
}
