package get.Project.Booking;
import get.Project.BusMainDemo.*;
import get.Project.Bus.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
public class Booking {
	//instance variable 
	String passangerName;
	int busNo;
	Date date;
	
public Booking(){
		Scanner input = new Scanner(System.in);
		System.out.println("enter Passanger Name :");
		passangerName=input.nextLine();
		System.out.println("enter Bus NO :");
		busNo=input.nextInt();
		System.out.println("enter Date with format dd-mm-yyyy");
		String DateInput = input.next();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date = dateFormat.parse(DateInput);// to convert string to date format
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public boolean isAvailable(ArrayList<Booking> bookings,ArrayList<Bus> buses) {
		int capacity = 0 ;
		for(Bus b:buses) {
		if(b.getbusNo()==busNo) {
			capacity = b.getCapacity();
		}
		}
		int booked=0;
		for(Booking b1:bookings) {
			if(b1.busNo==busNo && b1.date.equals(date) && capacity>=booked) {
				booked++;
			}
		}
		return capacity>booked?true:false;
		
	}
}

	
