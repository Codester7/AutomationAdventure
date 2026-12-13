package models.booking.apimethods;

import io.restassured.specification.RequestSpecification;
import models.booking.request.BookingRequest;
import models.booking.response.BookingIdResponse;

import static io.restassured.RestAssured.given;

public class BookingApi {


    private final RequestSpecification spec;

    BookingApi(RequestSpecification spec){
        this.spec=spec;
    }

    public BookingIdResponse bookingCreate(){
        return given()
                .spec(spec)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().as(BookingIdResponse.class);


    }

    public BookingRequest getbooking (Integer bookingId){
        return given()
                .spec(spec)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract().as(BookingRequest.class);
    }
}
