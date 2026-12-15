package tests;

import apimethods.BookingApi;
import models.booking.request.BookingRequest;
import models.booking.request.BookingDateRequest;
import models.booking.response.BookingIdResponse;
import org.testng.Assert;
import org.testng.annotations.Test;


public class GetTest extends BaseTest {

    @Test(description = "Тест GET запроса")
    public void TestGet() {
        BookingDateRequest dateRequest = new BookingDateRequest("2026-05-01", "2026-05-10");
        BookingRequest request = new BookingRequest("Walter", "White", 150, true, dateRequest, "Lunch and breakfast");

// Выполняю POST чтобы данные для GET были чистыми
        BookingIdResponse postResponse = bookingApi.createBooking(request);

        int bookingId = postResponse.getBookingid();
        System.out.println("Создана бронь с ID: " + bookingId);

// Выполняю GET
        BookingRequest get = bookingApi.getBooking(bookingId);

        Assert.assertEquals(get.getFirstname(), request.getFirstname());
        Assert.assertEquals(get.getLastname(), request.getLastname());
        Assert.assertEquals(get.getTotalprice(), request.getTotalprice());
        Assert.assertEquals(get.getDepositpaid(), request.getDepositpaid());
        Assert.assertEquals(get.getBookingdates().getCheckin(), request.getBookingdates().getCheckin());
        Assert.assertEquals(get.getBookingdates().getCheckout(), request.getBookingdates().getCheckout());
        Assert.assertEquals(get.getAdditionalneeds(), request.getAdditionalneeds());

    }
}
