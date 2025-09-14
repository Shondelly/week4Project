package listHomework;

import java.util.Arrays;

public class Week4Project {

	
	// i apologize if the comments on the code arent what you meant by commenting them. the instructions feel like they explain themselves so its the best way for me to word it back.
	// im usually good at solving problems if i understand what it means but i couldnt really figure out what you meant by that.
	public static void main(String[] args) {
		// Step 1 make an array for ages
		System.out.println("Question 1");
		int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
		// Step 1A subtract the first element of the array from last
		int result = ages[ages.length - 1] - ages[0];
		System.out.println(result);
		// Step 1B make an array with 9 elements array called ages 2 and do the same thing
		int[] ages2 = {17, 2, 8, 32, 46, 3, 9, 39, 47};
		
		int result2 = ages2[ages2.length - 1] - ages2[0];
		System.out.println(result2);
		// Step 1C loop through array find average ages
		int averageAge = 0;
		
		for (int number : ages2) {
			averageAge += number;
		}
		System.out.println("Average age " + averageAge / ages2.length);
		System.out.println("Question 2");
		// Step 2 make a string array of names
		String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
		// Step 2A find the average number of letters
		int averageLetter = 0;
		for (String name : names) {
			averageLetter += name.length();
		}
		System.out.println("Average letter length " + averageLetter / names.length);
		// Step 2B concatenate all letters
		String allNames = "";
		for (String name : names) {
			allNames += name + " ";
		}
		System.out.println(allNames);
		
		// 3 how do you access the last element of the array
		System.out.println("Question 3");
		System.out.println("Last element of names is "  + names[5]);
		// 4 how do you access the first element of the array
		System.out.println("Question 4");
		System.out.println("First element of ages is " + ages[0]);
		// 5 create a int nameLengths for names array
		System.out.println("Question 5");
		int[] nameLengths = new int[names.length];
		int i = 0;  // using a counter to help keep track
		for (String name : names) {
			nameLengths[i] = name.length();
			i++;
		}
		System.out.println("Name lengths " + Arrays.toString(nameLengths));
		// Step 6 write a lop and calculate sum of all elements in array.
		System.out.println("Question 6");
		int sum = 0;
		for (int number : nameLengths) {
			sum += number;
		}
		System.out.println("Sum of name lengths " + sum);
		// Step 7 make a method that concatenates a string by a number of int =
		System.out.println("Question 7");
		System.out.println(concatenatedWord("Hello", 3));
		
		// Step 8 take 2 strings called firstName and lastName and return a fullName with space
		System.out.println("Question 8");
		System.out.println(fullName("Shondel", "Fryson"));
		
		// Step 9 write a method that takes an array of int and returns true if the sum "< 100"
		System.out.println("Question 9");
		System.out.println(isGreater(ages2));
		
		// Step 10 write a method that takes an array of double and returns average
		System.out.println("Question 10");
		double[] money = {12.75, 25.50, 5.85, 16, 32.13, 50.08}; // have to make a double exist first
		System.out.println(averageDouble(money));
		
		// Step 11 write a method that takes 2 aray of doubles and returns if the average is greater in the first double vs second
		System.out.println("Question 11");
		double[] costOfBills = {27.03, 7.35, 14.12, 40, 13.17, 2.50}; // have to make a second double array
		System.out.println(isFirstGreater(money, costOfBills));
		
		// Step 12 write a method willBuyDrink that checks boolean isHotOutside and to check if moneyInPocket is greater then 10.50
		System.out.println("Question 12");
		System.out.println(willBuyDrink(false, 11));
		System.out.println(willBuyDrink(true, 10.49));
		System.out.println(willBuyDrink(true, 13));
		
		// Step 13 custome problem "will pass class" that checks if double is >= 70 and boolean for if before February
		System.out.println("Question 13");
		System.out.println(willPassClass(69, true));
		System.out.println(willPassClass(85, false));
		System.out.println(willPassClass(90, true));
	}
	
	public static boolean willPassClass(double grade, boolean isBeforeFebruary) {
		return grade > 70 && isBeforeFebruary;
	}
	
	public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
		return isHotOutside && moneyInPocket > 10.50;
	}
	
	
	
	public static boolean isFirstGreater(double[] x, double[] y) {
		double average1 = 0;
		double average2 = 0;
		for (double num : x) {
			average1 += num;
		}
		for (double num : y) {
			average2 += num;
		}
		return average1 / x.length > average2 / y.length; 
	}
	
	public static double averageDouble(double[] x) {
		double average = 0;
		for (double num : x) {
			average += num;
		}
		return average / x.length;
	}
	
	
	public static boolean isGreater(int[] x) {
		int sum = 0;
		for (int num : x) {
			sum += num;
		}
		return sum >100;
	}
	
	public static String fullName(String x, String y) {
		String fullName = x + " " + y;
		return fullName;
		
	}
	
	
	public static String concatenatedWord(String x, int y) {
		String result = "";
		for (int i = 0; i < y; i++) {
			result += x;
		}
		return result;
	} 

}
