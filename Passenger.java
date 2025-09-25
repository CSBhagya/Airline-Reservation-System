package airReservation;

import java.util.ArrayList;
import java.util.Scanner;

public class Passenger 
{
	static ArrayList<Flight>list=new ArrayList();
	static ArrayList<Reservation>reserv=new ArrayList();
	static Scanner scan=new Scanner(System.in);
	
	
	public static void main(String[] args)
	{
		list.add(new Flight(123,"Paris",5));
		list.add(new Flight(677,"Landon",5));
		list.add(new Flight(444,"Bangalore",5));
		while(true) 
		{
			System.out.println("\n-------Airline Reservation System----");
			System.out.println("1. DisplaybAvailable Seates");
			System.out.println("2. Book a Flight");
			System.out.println("3. View Reservation");
			System.out.println("4. Cancel Booking");
			System.out.println("5. Exit");
			System.out.println("6. Choose an Option");
			int choice=getValidIntegerInput();
			switch(choice) 
			{
			case 1:{
				displayAvailableFlight();
				break;
				
			}
			case 2:{
				bookFlight();
				break;
			
		}
		case 3:{
			viewReservation();
			break;
		}
		case 4:{
			cancelBooking();
		}
		case 5:{
			System.out.println("Exiting the Sytem");
			scan.close();
			return;
		}
		default:{
			System.out.println("Invalid Option,please try again");
		}
		
		
	}
		}
	}
	private static void cancelBooking() {
		System.out.println("Enter the name of the passenger to cancel the flight");
		String PassengerName=scan.next();
		Reservation reservationTocancel=null;
		for(Reservation r:reserv) {
			if(r.getName().equalsIgnoreCase(PassengerName)) {
				reservationTocancel=r;
				break;
			}
		}
		if(reservationTocancel!=null) {
			Flight flight=reservationTocancel.getFight();
			flight.setAvailabaleSeates(flight.getAvailabaleSeates()+1);
			reserv.remove(reservationTocancel);
			System.out.println("Reservation is cancelled for the passegener");
		}
		else {
			System.out.println("No reservation made yet  with the name"+PassengerName);
		}
		
	}
	private static void viewReservation() {
		if(reserv.isEmpty()) {
			System.out.println("NO reservation done yet!!!!!");
		}
		else {
			System.out.println("Reservation-----");
			for(Reservation r:reserv) {
				System.out.println("Passengername:"+r.getName());
				System.out.println("FlightNumber:"+r.getFight().getFlightNumber());
				System.out.println("Designation:"+r.getFight().getDesignation());
				System.out.println("--------------");
				
			}
		}
		
	}
	private static void bookFlight() {
		DisplayAvailableFlights();
		System.out.println("Enter the flight number to book a flight");
		int flightNumber=getValidIntegerInput();
		Flight selectFlight=null;
		for(Flight flight:list) {
			if(flight.getFlightNumber()==flightNumber) {
				selectFlight=flight;
				break;
			}
		}
		if(selectFlight==null) {
			System.out.println("Invalid Flight number.try again");
			return;
		}
		if(selectFlight.getAvailabaleSeats()>0) {
			System.out.println("Enter your name");
			String PassengerName=scan.next();
			Reservation reservation=new Reservation(passengerName,selectFlight);
			reserv.add(reservation);
			selectFlight.decreaseAvailableSeates();
			System.out.println("Booking Successful!!!!");
		}
		else {
			System.out.println("Sorry, Seates are not Availble");
			
			
		}
		
	}
	private static void displayAvailableFlight() {
		System.out.println("\n-----Available flights");
		for(Flight f:list) {
			System.out.println("FlightNumber:"+f.getFlightNumber()+",Designation:"+f.getDesignation()+",AvailableSeates:+"f.getAvailabaleSeates());
			
		
		}
		
	}
	private static int getVaildIntegerInput() {
		while(!Scan.hasNextInt()) {
			System.out.println("enter the proper number");
			scan.next();
			
		}
		return scan.nextInt();
		
	}

}
