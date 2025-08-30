package week04CodingProject;

import java.lang.reflect.Array;
import java.util.Arrays;



public class CodingProjectWeek04 {

	public static void main(String[] args) {

		/*
		 * 1. Create an array of int called ages that contains the following values: 3,
		 * 9, 23, 64, 2, 8, 28, 93.
		
		 * a. Programmatically subtract the value of the first element in the array from
		 * the value in the last element of the array (i.e. do not use ages[7] in your
		 * code). Print the result to the console.
		 * 
		 * b. Create a new array of int called ages2 with 9 elements (ages2 will be
		 * longer than the ages array, and have more elements).
		 * 
		 * i. Make sure that there are 9 elements of type int in this new array.
		 * 
		 * ii. Repeat the subtraction from Step 1.a. (Programmatically subtract the
		 * value of the first element in the new array ages2 from the last element of
		 * ages2).
		 * 
		 * iii. Show that using the index values for the elements is dynamic (works for
		 * arrays of different lengths).
		 * 
		 * c. Use a loop to iterate through the array and calculate the average age.
		 * Print the result to the console. /
		 */
		
		int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
		int first = ages[0];						//Access the first element in an array at index 0
		int last = ages[ages.length - 1];			//Access the last element in an array at index arrayName.length - 1.
		System.out.println(last - first);
	
		int[] ages2 = {6, 41, 39, 85, 20, 12, 53, 98, 64};		//ages2 is a slightly larger array but the code is very similar.
		int firstage = ages2[0];
		int lastage = ages2[ages2.length - 1];
		System.out.println(lastage - firstage);	
		
			
			double total = 0;
			int length = ages.length;		//Defined total. Length gives us the number of elements in the array.
			
			
	        for (int age : ages) {			//Enhanced for loop to calculate the total of all the ages in the ages array
	        	total += age;
	        	  
	        }
	        double average = total/length;		//Utilized the total and length to calculate the average and then, print it.
	        System.out.println(average); 		
	    
	        System.out.println("----------------------------------");		//added to keep track in the console
	       
				
		
		/*
		 * 2. Create an array of String called names that contains the following values:
		 * “Sam”, “Tommy”, “Tim”, “Sally”, “Buck”, “Bob”.
		 * 
		 * a. Use a loop to iterate through the array and calculate the average number
		 * of letters per name. Print the result to the console.
		 * 
		 * b. Use a loop to iterate through the array again and concatenate all the
		 * names together, separated by spaces, and print the result to the console.
		 * 
		 * /
		 */
		
		String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
		double totalLetters = 0;
		double averageLetters = 0;
		String name = "";
		
		for (int i = 0; i < names.length; i++) {	//traditional for loop
			totalLetters += names[i].length();		//total of the letters as it iterates through
			name += names[i] + " ";					//add names with a space between
			
		}
		averageLetters = totalLetters / names.length;	//calculates the average
		
		System.out.println("averageLetters = " + averageLetters);	//print lines for the average and the names concatenated with a space delimiter.
		System.out.println(name);
		
		
		
		
		/*
		 * 3. How do you access the last element of any array?
		 * 
		 * /
		 */
			//Array[Array.length - 1];
			
			
		/*
		 * 4. How do you access the first element of any array?
		 * 
		 * /
		 */
			//array[0]; 
		
		
		
		/*
		 * 5. Create a new array of int called nameLengths. Write a loop to iterate over
		 * the previously created names array and add the length of each name to the
		 * nameLengths array.
		 * 
		 * /
		 */
			int[] nameLengths = new int[names.length];  	
			for (int i = 0; i < names.length; i++) {		//traditional for loop
				nameLengths[i] = names[i].length();			
				
				
			}
		System.out.println(Arrays.toString(nameLengths));	//used toString in the print line to add the length of each name to the nameLengths array.
		
		/*
		 * 6. Write a loop to iterate over the nameLengths array and calculate the sum
		 * of all the elements in the array. Print the result to the console.
		 * 
		 * /
		 */
			 int sum = 0;

		        for (int nameLength : nameLengths) {		//Used an enhanced for loop to iterate through the nameLengths array and then calculate the sum.
		            sum += nameLength;						//counting each letter of every name
		                      
		    }
			
		        System.out.println("Prompt 6: " + sum);		//added a String just to keep track of the answer in the console.
		   
		        
		        
		// 7 - 13 above the Main are Method calls to test the Methods        
		        
		      //7
		        System.out.println("Method 7\t" + multiplyWord("Catherine", 3));
		        
		      //8
		        System.out.println("Method 8\t" + createFullName("Zairi", "Andrews"));
		        
		      //9
		       int [] birth = {25, 24, 25};
		        System.out.println("Method 9\t" + isSumGreaterThan100(ages2));  // to show that this works, I used the int[] ages2 = {6, 41, 39, 85, 20, 12, 53, 98, 64};
		        System.out.println("Method 9\t" + isSumGreaterThan100(birth));
		        
		      //10
		        double [] grades = {86, 100, 95, 89};							//created a doubles array name grades and called the Method to calculate the average.
		        System.out.println("Method 10\t" + calculateAverage(grades));
		        
		      //11
		        double [] grades2 = {100, 98, 100, 85};
		        System.out.println("Method 11\t" + isGreaterTwoArrays(grades, grades2)); //grades is not greater than grades2
		        
		      //12
		        System.out.println("Method 12\t" + willBuyDrink(true, 10.51));
		        
		      //13
		        System.out.println("Method 13\t" + isHealthyBMI(50, 155));
		        
		
	}// END OF MAIN	
		
			
		/*
		 * 7. Write a method that takes a String, word, and an int, n, as arguments and
		 * returns the word concatenated to itself n number of times. (i.e. if I pass in
		 * “Hello” and 3, I expect the method to return “HelloHelloHello”).
		 * 
		 * /
		 */
		
		public static String multiplyWord(String word, int n) {		//the Method will return a String
			String result = "";										//Used "" to hold whatever gets passed through
			for(int i = 0; i < n; i++) {
				result += word;										//the number of times the word will print
		}
			
		return result;
		}
		
		/*
		 * 8. Write a method that takes two Strings, firstName and lastName, and returns
		 * a full name (the full name should be the first and the last name as a String
		 * separated by a space).
		 * 
		 * /
		 */
		public static String createFullName(String firstName, String lastName) {
			
			String fullName = firstName + " " + lastName;
		
			return fullName;
		}
		
		/*
		 * 9. Write a method that takes an array of int and returns true if the sum of
		 * all the ints in the array is greater than 100.
		 * 
		 * /
		 */

		public static boolean isSumGreaterThan100(int[] numbers) {	//because it says, "returns true if the sum of all the ints is greater than 100", I used boolean.
			int number = 0;
			
			for (int numb : numbers) {		//enhanced for loop for every numb in numbers
				number += numb;
				}
			return number > 100;			//we are looking for the return to be greater than 100 and boolean will either be true or false.
//			if (number > 100) {
//				return true;			//Another option is to use an if else 
//			} else {
//				
//				return false;	
//			}
		}
		
		/*
		 * 10. Write a method that takes an array of double and returns the average of
		 * all the elements in the array.
		 * 
		 * /
		 */

		
		public static double calculateAverage(double[] array) {
			double sum = 0;
			for(double number: array) {				//enhanced for loop to iterate through and add it up and return the average.
				sum+=number;
			}
			return sum/array.length;
			}
		
		
		
		/*
		 * 11. Write a method that takes two arrays of double and returns true if the
		 * average of the elements in the first array is greater than the average of the
		 * elements in the second array.
		 * 
		 * /
		 */
		public static boolean isGreaterTwoArrays(double[] arr1, double[] arr2) {		//boolean because the return will be true or false
			double average1 = calculateAverage(arr1);
			double average2 = calculateAverage(arr2);
			
			if (average1 > average2) {
	            return true;
		} else {
			
			return false;
		
		}
		}
		/*
		 * 12. Write a method called willBuyDrink that takes a boolean isHotOutside, and
		 * a double moneyInPocket, and returns true if it is hot outside and if
		 * moneyInPocket is greater than 10.50.
		 * 
		 * .
		 */
		public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {	//As instructed
			
			
			if(isHotOutside && moneyInPocket > 10.50) {			//Used an if else. If all of the conditions are met, the return will be true, otherwise false.
				
				return true;
				
			} else {
				
				return false;
			}
			
		}
			
			
			
			
		/*
		 * 13. Create a method of your own that solves a problem. In comments, write
		 * what the method does and why you created it.
		 * 
		 * I chose this method because it was practical and a little different than what we have done in class.
		 * I created a Method to determine if a BMI is in the healthy range. I converted the cm to meters because most of the BMI charts utilze kg and lbs for weight and, inches and cm for height.
		 * /
		 */
		
		public static boolean isHealthyBMI(double kgs, double cm) {		//boolean for true/false.
			
			double meter = cm/100;										//BMI calculation is kg/m2 meters squared
			double Hbmi = kgs / (meter * meter);
			
			if(Hbmi >= 18.5 && Hbmi <= 24.9) {			// Used if else statement and gave the low and high end of the healthy BMI range of the chart I used.
				
				return true;							//If the BMI is in the healthy range, it will return true, otherwise false.
			} else {
				
				return false;
			}
		}
		
		
			
		
	
			
	

}// END OF CLASS
