package listHomework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ListLabs {

	public static void main(String[] args) {
	
		// 1. Why would we use a StringBuilder instead of a String? strings cant change they are immutable and take up memory but StringBuilders can be built up and change without taking memroy
		// 		a. Instantiate a new StringBuilder
			StringBuilder instantiate = new StringBuilder ();
		//		b. Append the characters 0 through 9 to it separated by dashes
			for (int i = 0; i < 10; i++) {
				if (i != 9) {
					instantiate.append(i + "-");
			} else {
				instantiate.append(i);
			}
			}
			System.out.println(instantiate.toString());
		// 				Note:  make sure no dash appears at the end of the StringBuilder

		
		// 2. List of String:
		//		a. Create a list of Strings 
			List<String> strings = new ArrayList<String>();
		//		b. Add 5 Strings to it, each with a different length
			// Arrays.asList("_", "_", "_", "_") also works for listing the array list
			strings.add("car");
			strings.add("elephant");
			strings.add("donkey");
			strings.add("apple");
			strings.add("ok");
		
		// 3. Write and test a method that takes a list of strings 
		//			and returns the shortest string
		System.out.println(findShortest(strings));
		// 4. Write and test a method that takes a list of strings 
		//			and returns the list with the first and last element switched
		System.out.println(swapElement(strings)); // the default print style it goes through has htme boxed in an aarray still
		List<String> swapped = swapElement(strings);
		for (String string : swapped) {
			System.out.println(string); // in this instance because we called the method one time prior itll swap it back to normal
		}
		
		// 5. Write and test a method that takes a list of strings 
		//			and returns a string with all the list elements concatenated to each other,
		// 			separated by a comma
			System.out.println(longString(swapped));
		
		// 6. Write and test a method that takes a list of strings and a string 
		//			and returns a new list with all strings from the original list
		// 			containing the second string parameter (i.e. like a search method)
		//	System.out.println(newLongString(swapped, "cat"));
			System.out.println("------------");
			List<String> searchResults = search(strings, "a");
			for (String result : searchResults) {
				System.out.println(result);
			}
			
		
		// 7. Write and test a method that takes a list of integers 
		//			and returns a List<List<Integer>> with the following conditions specified
		//			for the return value:
		//		a. The first List in the returned value contains any number from the input list 
		//			that is divisible by 2
		//		b. The second List contains values from the input list that are divisible by 3
		//		c. The third containing values divisible by 5, and 
		//		d. The fourth all numbers from the input List not divisible by 2, 3, or 5
			List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 30, 25, 15, 18, 24, 60);
		
			List<List<Integer>> sortedNumbers = numbersList(numbers);
			for (List<Integer> list : sortedNumbers) {
				for (Integer number : list) {
					System.out.println(number);
				}
				System.out.println("Next list --------");
			}
		// 8. Write and test a method that takes a list of strings 
		//			and returns a list of integers that contains the length of each string
			List<Integer>  stringLength = stringLengthTotal(strings);
			for (Integer I : stringLength)
			System.out.println(I);
		
		// 9. Create a set of strings and add 5 values
			Set<String> set = new HashSet<String>();
			set.add("Barney");
			set.add("HIII");
			set.add("Shoryuken");
			set.add("Up down Up Down");
			set.add("Byeee");
		
		// 10. Write and test a method that takes a set of strings and a character 
		//			and returns a set of strings consisting of all the strings in the
		// 			input set that start with the character parameter.
		Set<String> startsWithH = findAllThatSTartWith(set, 'H');
		for(String word : startsWithH) {
			System.out.println(word);
		}

		
		// 11. Write and test a method that takes a set of strings 
		//			and returns a list of the same strings
		List<String> resultList = convertSetToList(set);
		
		for (String listString : resultList) {
			System.out.println(listString);
		}
		

		// 12. Write and test a method that takes a set of integers 
		//			and returns a new set of integers containing only even numbers 
		//			from the original set
		
		Set<Integer> integerSet = new HashSet<Integer>();
		integerSet.add(2);
		integerSet.add(7);
		integerSet.add(14);
		integerSet.add(37);
		integerSet.add(50);
		Set<Integer> evenSet = evenNum(integerSet);
		for (Integer num : evenSet) {
			System.out.println(num);
		}
		

		
		// 13. Create a map of string and string and add 3 items to it where the key of each
		// 			is a word and the value is the definition of the word
		Map<String, String> dictionary = new HashMap<String, String>();
		dictionary.put("Apple", "A crunchy fruit. Usually red, green, or yellow");
		dictionary.put("Banana", "A yellow fruit you peel before eating");
		dictionary.put("Java", "A programming language made in 1995 and used even today");
		
		// 14. Write and test a method that takes a Map<String, String> and a string 
		// 			and returns the value for a key in the map that matches the
		// 			string parameter (i.e. like a language dictionary lookup)
		String value = search(dictionary, "Java");
		System.out.println(value);
		
		// 15. Write and test a method that takes a List<String> 
		//			and returns a Map<Character, Integer> containing a count of 
		//			all the strings that start with a given character
		Map<Character, Integer> counts = countStartingLetters(resultList);
		for (Character character : counts.keySet()) {
			System.out.println(character + "-" + counts.get(character));
		}

	}
	
	
	// Method 15:
	public static Map<Character, Integer> countStartingLetters(List<String> list) {
		Map<Character, Integer> results = new HashMap<Character, Integer>();
		
		for (String string : list) {
			char c = string.charAt(0);
			if (results.get(c) == null) {
				results.put(c,  1);
			} else {
				results.put(c,  results.get(c) + 1);
			}
		}
		return results;
	}
	
	
	// Method 14:
	public static String search(Map<String, String> map, String str) { // its asking to return the value of a key and our key is string so return string not Map
		for (String key : map.keySet()) {
			if (key.equals(str)) {
				return map.get(key);
			}
		}
		return "";
	}
	
	// Method 12:
	public static Set<Integer> evenNum(Set<Integer> set) {
		Set<Integer> result = new HashSet<Integer>();
		
		for (Integer num : set) {
			if (num % 2 == 0) {
				result.add(num);
			}
		}
		return result;
	}

	
	// Method 11: 
	public static List<String> convertSetToList(Set<String> set) {
		List<String> results = new ArrayList<String>();
		
		for (String string : set) {
			results.add(string);
		}
		
		return results;
		}
	


	// Method 10:
	public static Set<String> findAllThatSTartWith(Set<String> set, char c) {
		Set<String> results = new HashSet<String>();
		
		for (String string : set) {
			if (string.charAt(0) == c) {
				results.add(string);
			}
		}
		return results;
	}

	
	// Method 8:
	public static List<Integer> stringLengthTotal (List<String> list) {
		List<Integer> length = new ArrayList<Integer>();
		for(String str : list) {
			length.add(str.length());
		}
		return length;
	}

	
	// Method 7:
	public static List<List<Integer>> numbersList(List<Integer> num) {
		List<List<Integer>> numList = new ArrayList<List<Integer>>();
		numList.add(new ArrayList<Integer>()); // how the instructor got our list without having to name them like i did. and then just copy and paste
		 numList.add(new ArrayList<Integer>());
		 numList.add(new ArrayList<Integer>());
		 numList.add(new ArrayList<Integer>());
		//List<Integer> divideBy2 = new ArrayList<Integer>();
		//List<Integer> divideBy3 = new ArrayList<Integer>(); 
		//List<Integer> divideBy5 = new ArrayList<Integer>();
		//List<Integer> notDivided = new ArrayList<Integer>();
		for (Integer number : num) {
			if (number % 2 == 0) {
				numList.get(0).add(number);		
			}
			if (number % 3 == 0) {
				numList.get(1).add(number);
			}
			if (number % 5 == 0) {
				numList.get(2).add(number);
			}
			if (number % 2 != 0 && number % 3 != 0 && number % 5 != 0) {
				numList.get(3).add(number);
			}
		}
		return numList;
	}

	
	// Method 6:
	public static List<String> search(List<String> list, String query) {
		List<String> results = new ArrayList<String>();
		for (String string : list) {
			if (string.contains(query)) {
				results.add(string);
			}
		}
		return results;
	}
	
//	public static String newLongString(List<String> list, String str) {
//		StringBuilder LongString = new StringBuilder();
//		LongString.append(list + str);
//		return LongString.toString();
//			
//	}

	
	// Method 5:
	public static String longString(List<String> list) {
		StringBuilder result = new StringBuilder();
		for (String string : list) {
			result.append(string + ", ");
		}
		return result.toString();
	}
	
	
	
	// Method 4:
	public static List<String> swapElement(List<String> list) { // how do you gain access to the first and last
		String temp = list.get(0); // now our first element is stored in temp
		list.set(0, list.get(list.size() -1)); // now we override our first element with out last element
		list.set(list.size() - 1, temp); // now we use our temp which stored our first element so we can use it again
		return list;
	}
	
	
	
	// Method 3: 
	public static String findShortest(List<String> list) {
		String shortest = list.get(0);
		for (String string : list) {
			if (string.length() < shortest.length()) {
				shortest = string;
			}
		}
		return shortest;
	}
}


