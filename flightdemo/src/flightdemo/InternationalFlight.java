package flightdemo;

public record InternationalFlight(
		FlightDetails getFlightDetails

		) implements Flight {


	@Override
	public String getFlightCategory() {
		return "International";
	}

}