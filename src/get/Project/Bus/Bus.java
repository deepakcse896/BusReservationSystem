package get.Project.Bus;
import get.Project.Booking.*;
import get.Project.BusMainDemo.*;
public class Bus {//creating instance variable
	private int busNo;
	private boolean ac;
	private int capacity;//private used for encapsulation used to protect sensitive data
	public Bus(int busNo,boolean ac,int cap){//with parameter constructor
		this.busNo=busNo;//this pointer
		this.ac=ac;
		this.capacity=cap;
	}
	//to access private variable here by methods and assigning
	public int getCapacity() {//accessor method
		return capacity;
	}
	public boolean isAc() {
		return ac;
	}
	public int getbusNo() {
		return busNo;
	}
	public void setCapacity(int cap) {//mutator
		capacity=cap;
	}
	public void setAc(boolean val) {
		ac=val;
	}
	//to display the available bus informations 
	public void displayAvailableInformation(){
		System.out.println("Bus No :"+ busNo + "\t\tAc Availablity : " + ac + "\t\tCapacity of seats : " + capacity );
	}
}
