package airReservation;

public class Flight {
	private int flightNumber;
	private string designation;
	private int availableSeats;
	public Flight(int flightNumber, string designation, int availabaleSeats) {
		super();
		this.flightNumber = flightNumber;
		this.designation = designation;
		this.availabaleSeates = availabaleSeats;
	}
	public int getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(int flightNumber) {
		this.flightNumber = flightNumber;
	}
	public string getDesignation() {
		return designation;
	}
	public void setDesignation(string designation) {
		this.designation = designation;
	}
	public int getAvailabaleSeats() {
		return availabaleSeates;
	}
	public void setAvailabaleSeates(int availabaleSeats) {
		this.availabaleSeats = availabaleSeates;
	}
	@Override
	public String toString() {
		return "Flight [availabaleSeats=" + availabaleSeats + ", flightNumber=" + flightNumber + "]";
	}
	
	public void decreaseAvailableSeats() {
		if(availableSeates>0) {
			availableSeates--;
		}
	}

}
