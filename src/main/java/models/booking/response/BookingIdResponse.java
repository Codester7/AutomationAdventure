package models.booking.response;

public class BookingIdResponse {

    Integer bookingid;
    BookingResponse bookingResponse;

    public BookingIdResponse() {
    }

    public BookingIdResponse(Integer bookingid, BookingResponse bookingResponse) {
        this.bookingid = bookingid;
        this.bookingResponse = bookingResponse;

    }

    public Integer getBookingid() {
        return bookingid;
    }

    public void setBookingid(Integer bookingid) {
        this.bookingid = bookingid;
    }

    public BookingResponse getBooking() {
        return bookingResponse;
    }

    public void setBooking(BookingResponse bookingResponse) {
        this.bookingResponse = bookingResponse;
    }
}
