package flightdemo;

public record FlightDetails(
    int flightNumber,
    String airline,
    String source,
    String destination,
    double ticketPrice,
    FlightStatus status
) {
}