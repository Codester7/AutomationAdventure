package utils;

import models.booking.request.BookingDateRequest;
import models.booking.request.BookingRequest;
import net.datafaker.Faker;

import java.time.LocalDate;

public class BookingDataGenerator {

    private static final Faker faker = new Faker();

    public static BookingRequest generateBookingData() {
        LocalDate checkinDate = LocalDate.now().plusDays(faker.number().numberBetween(1, 30));
        LocalDate checkoutDate = checkinDate.plusDays(faker.number().numberBetween(1, 14));

        BookingDateRequest dates = new BookingDateRequest(
                checkinDate.toString(),   // Автоматически форматируется в "YYYY-MM-DD"
                checkoutDate.toString()
        );
        return new BookingRequest(faker.name().firstName(), faker.name().lastName(), faker.number().numberBetween(100, 20000), faker.bool().bool(), dates, faker.food().dish());
    }
}
