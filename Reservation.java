package airReservation;

public class Reservation {
	private String name;
	private Flight fight;
	public Reservation(String name, Flight fight) {
		super();
		this.name = name;
		this.fight = fight;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Flight getFight() {
		return fight;
	}
	public void setFight(Flight fight) {
		this.fight = fight;
	}
	@Override
	public String toString() {
		return "Reservation [name=" + name + ", fight=" + fight + "]";
	}
	
	

}
