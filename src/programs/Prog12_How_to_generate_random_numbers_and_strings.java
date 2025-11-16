package programs;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class Prog12_How_to_generate_random_numbers_and_strings {
	
	public static void main(String[] args) {
	
		// Approach 1 Random
		
		Random rand = new Random();
		
		int rand_num = rand.nextInt(100000);
		
		System.out.println(rand_num);
			
		double rand_dbl = rand.nextDouble(); // range 0.0 and less than 1.0
		
		System.out.println(rand_dbl);
		
		// Approach 2 Math
		
		System.out.println(Math.random());
		
		// Approach 3 Apache commans lang API
		
		String randNum = RandomStringUtils.randomNumeric(5);
		System.out.println(randNum);
		
		String randStr = RandomStringUtils.randomAlphabetic(2);
		System.out.println(randStr);
		
		String randchar = randStr+randNum;
		
		System.out.println(randchar);
		}

}
