package get.Project.BusMainDemo;
import get.Project.Booking.*;
import get.Project.Bus.*;
import java.util.ArrayList;
import java.util.Scanner;
public class BusDemo {
//Collection of java here using ArrayList concept
	public static void main(String[]args) {
	ArrayList<Bus/*class*/> buses/*object*/ = new ArrayList<Bus>();
	ArrayList<Booking> bookings=new ArrayList<Booking>();
	//set an value for arraylist obj
	buses.add(new Bus(1,true,2));
	int UserOpt = 1 ;
	for(Bus b:buses) {
		b.displayAvailableInformation();
	}
	while(UserOpt==1) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter 1 to booking and 2 to exit");
		UserOpt=input.nextInt()	;
		if(UserOpt==1) {
			Booking booking = new Booking();
			if(booking.isAvailable(bookings, buses)) {
				bookings.add(booking);
				System.out.println("Your Booking is COnfirmed");
			}
			else
				System.out.println("Sorry booking is filled try in another bus or date");
		}
		
		}
}
}