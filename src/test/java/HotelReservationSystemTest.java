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
        Hotel lakewood = new Hotel("Lakewood", 110, 90, 80, 80, 3);
        hotelReservationSystem.addHotel(lakewood);
        assertEquals(1, hotelReservationSystem.getHotels().size());
        assertEquals("Lakewood", hotelReservationSystem.getHotels().get(0).getName());
    }

    @Test
    void givenDateRange_WhenSearched_ShouldReturnCheapestHotel() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110, 90, 80, 80, 3));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 150, 50, 110, 50, 4));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220, 150, 100, 40, 5));

        String result = hotelReservationSystem.findCheapestHotel("10Sep2020, 11Sep2020");
        assertEquals("Lakewood, Total Rates: $220", result);
    }

    @Test
    void givenDateRangeWithWeekend_WhenSearched_ShouldReturnCheapestHotels() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110, 90, 80, 80, 3));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 150, 50, 110, 50, 4));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220, 150, 100, 40, 5));

        String result = hotelReservationSystem.findCheapestHotel("11Sep2020, 12Sep2020");
        assertTrue(result.contains("Lakewood") && result.contains("Bridgewood") && result.contains("Total Rates: $200"));
    }

    @Test
    void givenDateRange_WhenSearchedForCheapestBestRated_ShouldReturnBridgewood() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110, 90, 80, 80, 3));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 150, 50, 110, 50, 4));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220, 150, 100, 40, 5));

        String result = hotelReservationSystem.findCheapestBestRatedHotel("Regular: 11Sep2020, 12Sep2020");
        assertEquals("Bridgewood, Rating: 4 and Total Rates: $200", result);
    }

    @Test
    void givenDateRangeForRewardCustomer_WhenSearchedForCheapestBestRated_ShouldReturnRidgewood() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110, 90, 80, 80, 3));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 150, 50, 110, 50, 4));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220, 150, 100, 40, 5));

        String result = hotelReservationSystem.findCheapestBestRatedHotel("Reward: 11Sep2020, 12Sep2020");
        assertEquals("Ridgewood, Rating: 5 and Total Rates: $140", result);
    }

    @Test
    void givenInvalidDateRangeFormat_WhenSearched_ShouldThrowException() {
        assertThrows(InvalidHotelInputException.class, () -> {
            hotelReservationSystem.findCheapestBestRatedHotel("InvalidFormat");
        });
    }

    @Test
    void givenDateRange_WhenSearchedForBestRated_ShouldReturnRidgewood() {
        hotelReservationSystem.addHotel(new Hotel("Lakewood", 110, 90, 80, 80, 3));
        hotelReservationSystem.addHotel(new Hotel("Bridgewood", 150, 50, 110, 50, 4));
        hotelReservationSystem.addHotel(new Hotel("Ridgewood", 220, 150, 100, 40, 5));

        String result = hotelReservationSystem.findBestRatedHotel("11Sep2020, 12Sep2020");
        assertEquals("Ridgewood & Total Rates $370", result);
    }
}
