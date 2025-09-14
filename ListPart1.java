package listHomework;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class ListPart1 {


		// List are commonly used data Structures used to store collections of data unlike array which are fixed sizes these can have elements added or removed mid way.
		//ArrayLsit is the most common implementation
		
		/* 
		 * Vocabulary terms to know for Lists:
		List: An ordered collection of elements that can be accessed by their index.
		ArrayList: A class in Java that implements the List interface using an Array to store the elements.
		LinkedList: A class in Java that implements the List interface using a Linked List to store the elements.
		Element: An individual item in a List.
		Index: A numeric value that represents the position of an element in a List.
		Size: The number of elements in a List.
		Iterator: An object that provides a way to traverse the elements of a List.
		 */

		/*
		 * Methods to know for Lists:
		add(): A method used to add an element to a List.
		clear(): A method used to remove all elements from a List.
		contains(): returns true if the List contains the specified element, otherwise false.
		get(): A method used to retrieve an element from a List at a specified index.
		indexOf(): A method used to retrieve the index of a specified element in a List.
		isEmpty(): A method used to check if a List is empty.
		remove(): A method used to remove an element from a List.
		set(): A method used to replace an element in a List at a specified index.
		size(): returns the number of elements in the List.
		subList(): A method used to retrieve a portion of a List between two specified indexes.
		 */
		
	//QUESTION 1.A List of Integer called listNums has been created. A for loop is used to populate the List with elements, from one to whatever value is stored in the variable input endNum. 
	//Print the List to the console.
		static void createList(int endNum) {
			
			List<Integer> listNums = new ArrayList<>();
			
			for (int i = 1; i <= endNum; i++) {
			    listNums.add(i);
			}
		/***** DO NOT CHANGE THE CODE ABOVE THIS LINE *****/
		    // WRITE YOUR CODE HERE
			System.out.println(listNums);
		
		
		/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/	
		}
		 static void main(String[] args) {
			Scanner in = new Scanner(System.in);
			int endNum = in.nextInt();
			createList(endNum);
		
		 
		
	}
		 static void main1(String[] args) {
				Scanner in = new Scanner(System.in);
				int indexVal = in.nextInt();
				List<String> productList = new ArrayList<>(); 
				
				productList.add("Macbook");
				productList.add("HP Notebook");
				productList.add("iPhone 14");
				productList.add("Acer Aspire");
				productList.add("Windows Surface");
				productList.add("Galaxy S23");
			/***** DO NOT CHANGE THE CODE ABOVE THIS LINE *****/
			    
			    // WRITE YOUR CODE HERE
				if (indexVal >= 0 && indexVal < productList.size()) {
					
					System.out.println(productList.get(indexVal));
				} else {
					System.out.println("No product can be found with that product number.");
				}
				
					
			}
		 
//		 Given a List called tenWords that contains ten different words, write code that will find the values stored in 3 particular positions in the List tenWords and creates a new List 
//		 with those words.
//		 Create a new List of String called threeWords
//		 Given num1, num2, and num3 as indexes, retrieve three words stored in tenWords
//		 Populate the List threeWords with the three elements retrieved from tenWords
//		 After adding the three words to your new List, print out the List stored in threeWords to the console
//		 Error Checking:
//
//		 Check that each number entered for num1, num2, and num3 is a number from 0 to 9
//		 Otherwise, print "Sorry, there was an error getting a number you requested."
		 
			static void wordReplace(List<String> tenWords, int num1, int num2, int num3) {
				
			    // WRITE YOUR CODE HERE
		    List<String> threeWords = new ArrayList<String>();  
		    if (num1 >= 0 && num1 < 10 && num2 >0 && num2 < 10 && num3 >= 0 && num3 < 10) {
		    	threeWords.add(tenWords.get(num1));
		    	threeWords.add(tenWords.get(num1));
		    	threeWords.add(tenWords.get(num1));
		    	
		    	System.out.println(threeWords);
		    } else {
		    	System.out.println("Sorry, there was an error getting a number you requested.");
		    }













			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
			}

			public static void main2(String[] args) {
				Scanner in = new Scanner(System.in);
				int num1 = in.nextInt();
				int num2 = in.nextInt();
				int num3 = in.nextInt();
				
				List<String> tenWords = new ArrayList<String>();
				tenWords.add("Bumfuzzle");
				tenWords.add("Cattywampus");
				tenWords.add("Widdershins");
				tenWords.add("Gubbins");
				tenWords.add("Lollygag");
				tenWords.add("Malarkey");
				tenWords.add("Wabbit");
				tenWords.add("Impignorate");
				tenWords.add("Yarborough");
				tenWords.add("Bloviate");
				
				wordReplace(tenWords, num1, num2, num3);
				
			}
			
//			Given four int numbers stored in the variables num1, num2, num3, and num4
//			Create a List of Integer, give it a name
//			Store all of the values of the variables in the List as its elements
//			Add an element to the end of the List that stores the sum of all the values
//			Print the List to the console
			
			static void sumList(int num1, int num2, int num3, int num4) {
				
			    // WRITE YOUR CODE HERE
				List<Integer> newSumList = new ArrayList<Integer>();
				newSumList.add(num1);
				newSumList.add(num2);
				newSumList.add(num3);
				newSumList.add(num4);
				newSumList.add(num1 + num2 + num3 + num4);
				System.out.println(newSumList);


				
			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
			}

			public static void main3(String[] args) {
				Scanner in = new Scanner(System.in);
				int num1, num2, num3, num4;
				num1 = in.nextInt();
				num2 = in.nextInt();
				num3 = in.nextInt();
				num4 = in.nextInt();
				sumList(num1, num2, num3, num4);
				
			}
			
//			Given the value stored in the variable endNum, do the following:
//				Create a List of Integer called newList
//				Add the numbers 1 to endNum to the List using a loop
//				Then, print the first element from the List to the console using "The first number in the List is " + method to get the first element
//				Finally, print the last element of the List to the console using "The last number in the List is " + method to get the last element
//				The last element of the List should NOT be retrieved using a hard-coded index like someList.get(10)
//
//				Note: Before creating the List, check if endNum is greater than zero and if it is, then proceed creating the List. If endNum is not greater than zero, then simply print 
//				"Your List cannot be created with a number less than one."
			
			static void beginEnd(int endNum) {
			    
			    // WRITE YOUR CODE HERE
//		        List<Integer> newList = new ArrayList<Integer>();
//		        if (endNum > 0) {
//		        	for (int i = 1; i < endNum; i++) {
//		        		newList.add(i);
//		        	} 
//		        	System.out.println("The first number in the List is" + newList.get(0));
//		        	System.out.println("The last number in the List is " + newList.get(newList.size() - 1));
//
//		        } else {
//		        	System.out.println("Your List cannot be created with a number less then one.");
//		        }
		        
				if ( endNum > 0 ) {
				    List<Integer> newList = new ArrayList<>();
				    for ( int i = 1; i <= endNum; i++ ) {
				        newList.add(i);
				    }
			        
				    System.out.println("The first number in the List is " + newList.get(0));
				    System.out.println("The last number in the List is " + newList.get(newList.size()-1));
				    
				} else {
				    System.out.println("Your List cannot be created with a number less than one.");
				}




			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/ 
			}
			public static void main4(String[] args) {
				Scanner in = new Scanner(System.in);
				int endNum = in.nextInt();
			
				beginEnd(endNum);
			}
			//What will print to the console when the following code runs?
			//List<Integer> newInts = new ArrayList<>();
			//newInts.add(143);
			//newInts.add(-93);
			//newInts.add(54992);
			//newInts.add(17);
			//
			//System.out.println(newInts.get(newInts.size()));
			// an out of bounds exception because its trying to retrieve an index of 4 which doesnt exist because it starts at 0 even though there are 4 there		
			
			
			
			
			
			
			
//			Given a List of String called words and containing 5 values entered by the user stored in the variables word1,word2, word3, word4, and word5, create a new List.
//			Create a new List of String called newList
//			This new List will contain every other List item from the original List called words starting with the first item
//			When done populating newList, execute your code to see what prints to the console

			
//			static void halfList(List<String> words) {
//			    
//				  // WRITE YOUR CODE HERE
//			    static void halfList(List<String> words) {
//			        List<String> newList = new ArrayList<String>();
//
//			        for (int i = 0; i < words.size(); i++) {
//			            if (i % 2 == 0) {
//			                newList.add(words.get(i));
//			            }
//			        }
			
			
//			List<String> newList = new ArrayList<>();
//			
//			for(int i = 0; i < words.size(); i++) {
//			    if ( i % 2 == 0 ) {
//			        newList.add(words.get(i).toString());
//			    }
//			}
//
//
//				/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
//					System.out.println("The old List is: " + words);
//					System.out.println("The new List is: " + newList);
//				}
//				public static void main5(String[] args) {
//					Scanner in = new Scanner(System.in);
//					String word1, word2, word3, word4, word5;
//					word1 = in.nextLine();
//					word2 = in.nextLine();
//					word3 = in.nextLine();
//					word4 = in.nextLine();
//					word5 = in.nextLine();
//					List<String> words = new ArrayList<>();
//					words.add(word1);
//					words.add(word2);
//					words.add(word3);
//					words.add(word4);
//					words.add(word5);
//					
//					halfList(words);
//				}
					
			
			
//			Given a List of String called words and containing 5 values entered by the user stored in the variables word1,word2, word3, word4, and word5, create a new List.
//			Create a new List of String called newList
//			This new List will contain every other List item from the original List called words starting with the first item
//			When done populating newList, execute your code to see what prints to the console
			
			static List squaredList(int num1, int num2, int num3, int num4, int num5) {
			 	
			    // WRITE YOUR CODE HERE
		        List<Integer> squaredNums = new ArrayList<Integer>();
		        
		        squaredNums.add(num1 * num1);
		        squaredNums.add(num2 * num2);
		        squaredNums.add(num3 * num3);
		        squaredNums.add(num4 * num4);
		        squaredNums.add(num5 * num5);
				return squaredNums;
				
			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/		
			}
			public static void main6(String[] args) {
				Scanner in = new Scanner(System.in);
				int num1 = in.nextInt();
				int num2 = in.nextInt();
				int num3 = in.nextInt();
				int num4 = in.nextInt();
				int num5 = in.nextInt();
				System.out.println(squaredList(num1,num2,num3,num4,num5));
			}
			
			
//			Given a List of char called alphabet, search the List for the char stored in userLetter and print to the console the index value of that char.
			
			static void findLetter(List<Character> alphabet, char userLetter) {
				
			    // WRITE YOUR CODE HERE
				System.out.println(alphabet.indexOf(userLetter));
				
				
				for (int i = 0; i < alphabet.size(); i++) {
				    if (alphabet.get(i) == userLetter) {
				        System.out.println("The index of " + userLetter + " is " + i);
				        
				        
				        //Instructor
				        
				        int valueIndex = alphabet.indexOf(userLetter);
						System.out.println(valueIndex);
				    }
				}
			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
			}
			public static void main7(String[] args) {
				Scanner in = new Scanner(System.in);
				char userLetter = in.next().charAt(0);
				
				List<Character> alphabet = new ArrayList<>();
				for (int i = 97; i < (97+26); i++) {
				    alphabet.add((char) i);
				}
				
				findLetter(alphabet, userLetter);
			}
			
			
//			Given a variable int called userNumber, create a List of Factors and print the List to the console.
//			Create a List of Integer Factors by declaring a new List variable, name it factorNum
//			Finds all the positive factors of userNumber using a loop from 1 to userNumber
//			In the loop, store the factors of userNumber as elements of the factorNum List
//			Finally, print the List to the console
//			Note: All values of userNumber will have two (2) possible factors at a minimum: one (1) and userNumber.
			
			
			static void factors(int userNumber) {

			    // WRITE YOUR CODE HERE

				List<Integer> factorNum = new ArrayList<Integer>();
			    
			    for (int i = 1; i <= userNumber; i++) {
			        if (userNumber % i == 0) {
			            factorNum.add(i);
			        }
			    }
			    System.out.println(factorNum);







				
			/***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
			}

			public static void main9(String[] args) {
				Scanner in = new Scanner(System.in);
				int userNumber = in.nextInt();
				factors(userNumber);
			}
			
			
			static void main10(String[] args) {
			      
		        LinkedList<String> line = new LinkedList<String>();
		        line.add("Amanda");
		        line.add("Brad");
		        line.add("Cori");
		      
		        System.out.println("People in line: " + line);
		        System.out.println("First person in line was: " + line.get(0));
		        System.out.println("The last person in line was: " + line.get(2));
		          
		    /***** DO NOT CHANGE THE CODE ABOVE THIS LINE *****/
		          
		        // WRITE YOUR CODE HERE
		        line.remove(0);
		        line.add("Danny");
		        
		        
		    
		    /***** DO NOT CHANGE THE CODE BELOW THIS LINE *****/
		        System.out.println("People in line now: " + line);
		        System.out.println("Now the first person in line is: " + line.get(0));
		        System.out.println("The last person in line is: " + line.get(2));
		    }
			
			
}






