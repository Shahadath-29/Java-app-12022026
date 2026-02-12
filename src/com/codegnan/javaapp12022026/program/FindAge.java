package com.codegnan.javaapp12022026.program;
import java.util.Scanner;
//import java.time.LocalDate;
//import java.time.Period;
public class FindAge {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		String[] months= {"january","febraury","march","april","may","june","july","august","september","october","november","december"};
		System.out.print("enter yor date of birth(dd-mm-yyyy):");
		String dateOfBirth = scanner.nextLine();
		
		int date = Integer.parseInt(dateOfBirth.substring(0, 2));
		int month = Integer.parseInt(dateOfBirth.substring(3, 5));
		int year = Integer.parseInt(dateOfBirth.substring(6));
		
		int age = 0;
		
		if(month == 2 && date>12) {
			age = 2025 - year;
		}else if (month<2) {
			age = 2026 - year;
		}else {
			age = 2025 - year;
		}
		
		System.out.println("Date of Birth is: " + months[month - 1] + "-" + date + "-" + year);
		System.out.println("Age :" + age + "years");
		
		
		
		
		
		
		/*System.out.print("Enter your birth date: ");
		int date = scanner.nextInt();
		System.out.print("Enter your birth month: ");
		int month = scanner.nextInt();
		System.out.print("Enter your birth year: ");
		int year = scanner.nextInt();
		
		System.out.println("Date of Birth is: " + months[month - 1] + "-" + date + "-" + year);
		
		 LocalDate birthDate = LocalDate.of(year, month, date);
	        LocalDate currentDate = LocalDate.now();

	        Period age = Period.between(birthDate, currentDate);

	        System.out.println("Your Age is: " + age.getYears()  + " years " + age.getMonths() + " months " + age.getDays() + " days");*/
		

		
		
	}

}
