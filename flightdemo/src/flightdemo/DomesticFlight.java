package flightdemo;

public record DomesticFlight(
		FlightDetails getFlightDetails
		) implements Flight{


	@Override
	public String getFlightCategory() {
		return "Domestic";
	}

}
