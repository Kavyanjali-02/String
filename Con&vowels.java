package Strings;

import java.util.Scanner;

public class ConsAndVowels {
public static void main(String[]args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter String");
		String s=sc.nextLine();
		int Con=0;
		int Vowels=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if((c=='a')||(c=='e')||(c=='i')||(c=='o')||(c=='u')) {
			     Con++;
				
			}
			else {
				Vowels++;
			}
		

}
		System.out.println(Con++);
		System.out.println(Vowels++);
				
}
}
