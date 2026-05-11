import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HotelReservationSystemTest {
    private HotelReservationSystem hotelReservationSystem;

    @BeforeEach
    void setUp() {
        hotelReservationSystem = new HotelReservationSystem();
    }

    @Test
    void givenHotel_WhenAdded_ShouldReturnTrue() {
        Hotel lakewood = new Hotel("Lakewood", 110);
        hotelReservationSystem.addHotel(lakewood);
        assertEquals(1, hotelReservationSystem.getHotels().size());
        assertEquals("Lakewood", hotelReservationSystem.getHotels().get(0).getName());
    }

    @Test
    void givenDateRange_WhenSearched_ShouldReturnCheapestHotel() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 160));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220));

        String result = hotelReservationSystem.findCheapestHotel("10Sep2020, 11Sep2020");
        assertEquals("Lakewood, Total Rates: $220", result);
    }
}
