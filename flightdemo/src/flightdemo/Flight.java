package flightdemo;

public sealed interface  Flight permits DomesticFlight,InternationalFlight{
	
	FlightDetails getFlightDetails();
	String getFlightCategory();
	
	

	
}