import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HotelReservationSystem {
    private List<Hotel> hotels;

    public HotelReservationSystem() {
        this.hotels = new ArrayList<>();
    }

    public void addHotel(Hotel hotel) {
        this.hotels.add(hotel);
    }

    public List<Hotel> getHotels() {
        return hotels;
    }

    public String findCheapestHotel(String dateRange) {
        // Parse the dates. Input is like "10Sep2020, 11Sep2020"
        String[] dates = dateRange.split(",");
        int numberOfDays = dates.length;

        Hotel cheapestHotel = hotels.stream()
                .min(Comparator.comparingInt(hotel -> hotel.getWeekdayRegularRate() * numberOfDays))
                .orElse(null);

        if (cheapestHotel != null) {
            int totalRates = cheapestHotel.getWeekdayRegularRate() * numberOfDays;
            return cheapestHotel.getName() + ", Total Rates: $" + totalRates;
        }

        return "No hotels available";
    }
}
