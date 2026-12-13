package tests;

import models.booking.request.BookingDateRequest;
import models.booking.request.BookingRequest;
import models.booking.response.BookingIdResponse;
import models.booking.response.BookingResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PutTest extends BaseTest{

    @Test(description = "Тест PUT запроса")
    public void TestPut() {
        BookingDateRequest postDateRequest = new BookingDateRequest("2026-05-01", "2026-05-10");
        BookingRequest postRequest = new BookingRequest("Walter", "White", 150, true, postDateRequest, "Lunch and breakfast");

// Выполняю POST чтобы данные для PUT были чистыми
        BookingIdResponse postResponse =
                given()
                        .spec(requestSpecification)
                        .body(postRequest)
                        .log().all()
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract().as(BookingIdResponse.class);

        int bookingId = postResponse.getBookingid();
        System.out.println("Создана бронь с ID: " + bookingId);

        BookingDateRequest putDataRequest = new BookingDateRequest("2027-05-01", "2028-05-10");
        BookingRequest putRequest = new BookingRequest("Jessie", "Pinkman", 210, true, putDataRequest, "Only Lunch");

// Выполняю PUT
        BookingResponse putResponse =
                given()
                        .spec(requestSpecification)
                        .cookie("token",getBaseAuth())
                        .log().all()
                        .body(putRequest)
                        .when()
                        .put("/booking/" + bookingId)
                        .then()
                        .statusCode(200)
                        .extract().as(BookingResponse.class);

        //проверка полей после PUT запроса
        Assert.assertEquals(putResponse.getFirstname(), putRequest.getFirstname());
        Assert.assertEquals(putResponse.getLastname(), putRequest.getLastname());
        Assert.assertEquals(putResponse.getTotalprice(), putRequest.getTotalprice());
        Assert.assertEquals(putResponse.getDepositpaid(), putRequest.getDepositpaid());
        Assert.assertEquals(putResponse.getBookingdates().getCheckin(), putRequest.getBookingdates().getCheckin());
        Assert.assertEquals(putResponse.getBookingdates().getCheckout(), putRequest.getBookingdates().getCheckout());
        Assert.assertEquals(putResponse.getAdditionalneeds(), putRequest.getAdditionalneeds());


    }
}
