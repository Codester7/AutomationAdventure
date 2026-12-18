package apimethods;

import io.qameta.allure.Step;
import io.restassured.specification.RequestSpecification;
import models.booking.request.BookingRequest;
import models.booking.response.BookingDatesResponse;
import models.booking.response.BookingIdResponse;
import models.booking.response.BookingResponse;
import utils.BookingDataGenerator;

import static io.restassured.RestAssured.given;

public class BookingApi {


    private final RequestSpecification spec;

    public BookingApi(RequestSpecification spec) {
        this.spec = spec;
    }
    @Step("Создание бронирования")
    public BookingIdResponse createBooking(BookingRequest body) {
        return given()
                .spec(spec)
                .body(body)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().as(BookingIdResponse.class);
    }
    @Step("Создание бронирования")
    public BookingIdResponse createBooking() {
        BookingRequest request = BookingDataGenerator.generateBookingData();
        return createBooking(request);
    }

    @Step("Получение информации о бронировании")
    public BookingRequest getBooking(Integer bookingId) {
        return given()
                .spec(spec)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract().as(BookingRequest.class);
    }
    @Step("Обновление информации по бронированию")
    public BookingResponse updateBooking(BookingRequest body, String token, Integer bookingId) {
        return given()
                .spec(spec)
                .cookie("token", token)
                .body(body)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract().as(BookingResponse.class);
    }
    @Step("Удаление записи о бронировании")
    public void deleteBooking(String token, Integer bookingId) {
        given()
                .spec(spec)
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);

    }
}
