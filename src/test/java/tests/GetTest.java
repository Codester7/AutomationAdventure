package tests;


import models.booking.request.BookingRequest;
import models.booking.response.BookingIdResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BookingDataGenerator;


public class GetTest extends BaseTest {

    @Test(description = "Тест GET запроса")
    public void testGet() {
// генерю тут данные чтобы не руками
        BookingRequest request = BookingDataGenerator.generateBookingData();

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
