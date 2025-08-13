package Strings;

public class StringPalindrome {

	public static void main(String[]args) {
		String rev=" ";
		String s="madam";
		for(int i=s.length()-1;i>=0;i--) {
			char c=s.charAt(i);
			rev=rev+c;
		}
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("equal");
		}
		else {
			System.out.println("not equal");
		}
	}
}
