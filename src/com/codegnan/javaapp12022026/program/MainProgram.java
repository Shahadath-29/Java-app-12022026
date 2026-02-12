package com.codegnan.javaapp12022026.program;
import java.util.Scanner;
class MainProgram {

	public static void main(String[] args) {
		int count = 0,count1 = 0,count2 = 0,count3 = 0,count4 = 0;
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the sentence: ");
		String sentence = scanner.nextLine();
		String sentence1 = sentence.toLowerCase();
		
		for(int index = 0;index < sentence1.length();index++) {
			if(sentence1.charAt(index) == 'a'){
				 count++;
			}else if(sentence1.charAt(index) == 'e'){
				 count1++;
			 }else if(sentence1.charAt(index) == 'i'){
				 count2++;
			 }else if(sentence1.charAt(index) == 'o'){
				 count3++;
			} else if(sentence1.charAt(index) == 'u'){
				 count4++;
			 }
			
		}
		System.out.println("a appeared in sentence1 "+count );
		System.out.println("e appeared in sentence1 "+count1 );
		System.out.println("i appeared in sentence1 "+count2 );
		System.out.println("o appeared in sentence1 "+count3 );
		System.out.println("u appeared in sentence1 "+count4 );
	}

}