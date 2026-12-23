package java_8_features;

import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class DateTimeExample {

	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		LocalTime current = LocalTime.now();
		LocalDateTime timeStamp = LocalDateTime.now();
		System.out.println(today);
		System.out.println(current);
		System.out.println(timeStamp);
		System.out.println("==========================");
		LocalDate newYearDay = LocalDate.of(2026, 1, 1);
		System.out.println(newYearDay);
		System.out.println("==========================");
		LocalDate tomorrow = today.plus(1, ChronoUnit.DAYS);
		System.out.println(tomorrow);
		LocalDate yesterday = today.minus(1, ChronoUnit.DAYS);
		System.out.println(yesterday);

	}

}






