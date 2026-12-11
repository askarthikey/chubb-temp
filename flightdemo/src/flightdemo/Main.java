package flightdemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class Main {
	static List<Flight> flights = new ArrayList<>();

	   
    static {
        flights.addAll(List.of(

            new DomesticFlight(
                new FlightDetails(101, "Air India", "Pune",
                    "Delhi", 5500, FlightStatus.SCHEDULED)
            ),

            new DomesticFlight(
                new FlightDetails(102, "IndiGo", "Mumbai",
                    "Bangalore", 4500, FlightStatus.BOARDING)
            ),

            new DomesticFlight(
                new FlightDetails(103, "Vistara", "Delhi",
                    "Mumbai", 6200, FlightStatus.DELAYED)
            ),

            new InternationalFlight(
                new FlightDetails(201, "Emirates", "Mumbai",
                    "Dubai", 18000, FlightStatus.SCHEDULED)
            ),

            new InternationalFlight(
                new FlightDetails(202, "Qatar Airways", "Delhi",
                    "London", 45000, FlightStatus.BOARDING)
            ),

            new InternationalFlight(
                new FlightDetails(203, "Air India", "Bangalore",
                    "Singapore", 22000, FlightStatus.DEPARTED)
            )
        ));
    }

    public static void main(String[] args) {

    	flights.forEach(flight ->{FlightDetails d = flight.getFlightDetails();
		String flightInfo =  """
    			====================
    			Fight details
    			=====================
    			Flight Number: %d
    			Airline		 : %s
    			Source		 : %s
    			Destination  : %s
    			TicketPrice	 : %.2f
    			Status 		 : %s
    			""".formatted(
    					d.flightNumber(),
    					d.airline(),
    					d.source(),
    					d.destination(),
    					d.ticketPrice(),
    					d.status()
    					);
    	
    	System.out.println(flightInfo);
    	
    	});
    	
    	
    	
    	System.out.println("With VAR");
		  Map<Integer, Flight> flightMap= new HashMap<Integer, Flight>();
		  flights.forEach(f ->
		    flightMap.put(f.getFlightDetails().flightNumber(), f)
		);
		  var selectedFlight= flightMap.get(201);
		  var flightResult= Optional.ofNullable(selectedFlight);
		  flightResult.ifPresentOrElse(flight -> {
			  var d=flight.getFlightDetails();
			  System.out.println(
					  """
			  			=== Flight Details====
		 		Flight Number : %d
		 		Airline 	  : %s
		 		Source        : %s
		 		Destination   : %s
		 		Ticket Price  : %.2f
		 		Status        : %s
		 		
		 		""".formatted(
		 			d.flightNumber(),
		 			d.airline(),
		 			d.source(),
		 			d.destination(),
		 			d.ticketPrice(),
		 			d.status()
		 				));
		  },
				  ()-> System.out.println("flight not found")
					  
					); 
			  
	 
		  } 
    	
    	
//        System.out.println("===== ALL FLIGHTS =====");
//
//        flights.forEach(flight -> {
//            FlightDetails d = flight.getFlightDetails();
//
//            System.out.println(
//                d.flightNumber() + " | " +
//                d.airline() + " | " +
//                d.source() + " -> " +
//                d.destination() + " | " +
//                d.ticketPrice() + " | " +
//                flight.getFlightCategory() + " | " +
//                d.status()
//            );
//        });
        
//        flights.sort((f1,f2)->Double.compare(f1.getFlightDetails().ticketPrice(),f2.getFlightDetails().ticketPrice()));
//        flights.forEach(f->System.out.println(f.getFlightDetails().airline()+" - "+f.getFlightDetails().ticketPrice()));
//        
//       System.out.println("FInd unique destinations");
//       Set<String> destinations = new HashSet<String>();
//       flights.forEach(f->destinations.add(f.getFlightDetails().destination()));
//       System.out.println(destinations);
    	//count scheduled flights
		//find the most expensive flight,print airline and tic price
		//group flight by category,,print airline and destination
		//check any flight which is cancelled
		//find the flights costing less thn 10k ,print airline and tic price"
        // 1.
//        long c = flights.stream().filter(f->f.getFlightDetails().status().equals(FlightStatus.SCHEDULED)).count();
//        System.out.println(c);
//       
//        // 2
//        Flight f =flights.stream().max((a,b)->Double.compare(a.getFlightDetails().ticketPrice(), b.getFlightDetails().ticketPrice())).orElseThrow();
//        System.out.println(f.getFlightDetails());
        
//        Map<Integer,Flight> flightMap = new HashMap<Integer,Flight>();
//        flights.forEach(f->flightMap.put(f.getFlightDetails().flightNumber(), f));
//        Flight selectedFlight = flightMap.get(201);
//        if(selectedFlight!=null) {
//        	System.out.println(selectedFlight.getFlightDetails());
//        }
////        Optional<Flight> selectedFlight2 = Optional.ofNullable(flightMap.get(2012));
//////        selectedFlight2.ifPresent(flight -> System.out.println(flight.getFlightDetails().airline()));
////        String airline = selectedFlight2.map(flight -> flight.getFlightDetails().airline()).orElse("Flight Not found");
////        System.out.println(airline);
//        
//        Flight airline = Optional.ofNullable(flightMap.get(2012)).orElseThrow(()->new RuntimeException("Not found!!"));
////    selectedFlight2.ifPresent(flight -> System.out.println(flight.getFlightDetails().airline()));
//        System.out.println(airline);
        
//       //6
//        System.out.println("1: ");
//       flights.stream().filter(f->f.getFlightDetails().source().equals("Mumbai")).map(f->f.getFlightDetails().airline()).forEach(System.out::println);
//       System.out.println("=================");
//       //7
//       System.out.println("2: ");
//       flights.stream().filter(f->(f.getFlightDetails().ticketPrice()>=5000 && f.getFlightDetails().ticketPrice()<=20000)).map(f->f.getFlightDetails().airline()).forEach(System.out::println);
//       System.out.println("=================");
//       //8
//       System.out.println("3: ");
//       flights.stream().sorted((a,b)->a.getFlightDetails().airline().compareTo(b.getFlightDetails().airline())).map(f->f.getFlightDetails().airline()).forEach(System.out::println);
//    	
//    	
//    	Optional<Flight> international = flights.stream().filter(f->f.getFlightCategory().equals("International")).min((a,b)->Double.compare(a.getFlightDetails().ticketPrice(), b.getFlightDetails().ticketPrice()));
//    						
//    		String ans = international.map(f->(f.getFlightDetails().airline()+" - "+f.getFlightDetails().ticketPrice())).orElse("No flight found");
//    		System.out.println(ans);
}
