package java8features;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTimeAPI {

	public static void main(String[] args) {
		//Date
		LocalDate date = LocalDate.now();
		System.out.println("Date :" + date);
		
		//Time
		LocalTime time = LocalTime.now();
		System.out.println("Time :" + time);
		
		//Date and Time
		LocalDateTime datetime = LocalDateTime.now();
		System.out.println("Date&Time :" + datetime);
		
	}

}
