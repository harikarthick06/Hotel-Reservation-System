import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
        String[] dates = dateRange.split(",\\s*");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMMyyyy");

        long minRate = Long.MAX_VALUE;
        List<String> cheapestHotels = new ArrayList<>();

        for (Hotel hotel : hotels) {
            long totalRate = 0;
            for (String dateStr : dates) {
                String cleanDate = dateStr.replaceAll("\\(.*?\\)", "").trim();
                LocalDate date = LocalDate.parse(cleanDate, formatter);
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                    totalRate += hotel.getWeekendRegularRate();
                } else {
                    totalRate += hotel.getWeekdayRegularRate();
                }
            }

            if (totalRate < minRate) {
                minRate = totalRate;
                cheapestHotels.clear();
                cheapestHotels.add(hotel.getName());
            } else if (totalRate == minRate) {
                cheapestHotels.add(hotel.getName());
            }
        }

        if (cheapestHotels.isEmpty()) {
            return "No hotels available";
        }

        return String.join(" and ", cheapestHotels) + ", Total Rates: $" + minRate;
    }

    public String findCheapestBestRatedHotel(String input) {
        if (input == null || !input.matches("^(Regular|Reward):\\s*(\\d{2}[A-Za-z]{3}\\d{4}.*?)(,\\s*\\d{2}[A-Za-z]{3}\\d{4}.*?)*$")) {
            throw new InvalidHotelInputException("Invalid Input Format");
        }

        String[] parts = input.split(":");
        CustomerType customerType = CustomerType.valueOf(parts[0].trim().toUpperCase());
        String[] dates = parts[1].split(",\\s*");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMMyyyy");

        long minRate = Long.MAX_VALUE;
        int maxRating = -1;
        Hotel bestHotel = null;

        for (Hotel hotel : hotels) {
            long totalRate = 0;
            for (String dateStr : dates) {
                String cleanDate = dateStr.replaceAll("\\(.*?\\)", "").trim();
                LocalDate date = LocalDate.parse(cleanDate, formatter);
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                boolean isWeekend = (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY);
                if (customerType == CustomerType.REWARD) {
                    totalRate += isWeekend ? hotel.getWeekendRewardRate() : hotel.getWeekdayRewardRate();
                } else {
                    totalRate += isWeekend ? hotel.getWeekendRegularRate() : hotel.getWeekdayRegularRate();
                }
            }

            if (totalRate < minRate) {
                minRate = totalRate;
                maxRating = hotel.getRating();
                bestHotel = hotel;
            } else if (totalRate == minRate) {
                if (hotel.getRating() > maxRating) {
                    maxRating = hotel.getRating();
                    bestHotel = hotel;
                }
            }
        }

        if (bestHotel == null) {
            return "No hotels available";
        }

        return bestHotel.getName() + ", Rating: " + bestHotel.getRating() + " and Total Rates: $" + minRate;
    }

    public String findBestRatedHotel(String dateRange) {
        String[] dates = dateRange.split(",\\s*");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMMyyyy");

        int maxRating = -1;
        Hotel bestHotel = null;

        for (Hotel hotel : hotels) {
            if (hotel.getRating() > maxRating) {
                maxRating = hotel.getRating();
                bestHotel = hotel;
            }
        }

        if (bestHotel == null) {
            return "No hotels available";
        }

        long totalRate = 0;
        for (String dateStr : dates) {
            String cleanDate = dateStr.replaceAll("\\(.*?\\)", "").trim();
            LocalDate date = LocalDate.parse(cleanDate, formatter);
            DayOfWeek dayOfWeek = date.getDayOfWeek();
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                totalRate += bestHotel.getWeekendRegularRate();
            } else {
                totalRate += bestHotel.getWeekdayRegularRate();
            }
        }

        return bestHotel.getName() + " & Total Rates $" + totalRate;
    }
}
