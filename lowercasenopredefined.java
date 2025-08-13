package NewString;

public class LowercasenoPredefined {
	public static void main(String[]args) {
		String s="Sathya";
		String s1=" ";
		for(int i=0;i<=s.length()-1;i++) {
			char c=s.charAt(i);
			if((c>='A') && (c<='Z')) {
				
			s1=s1+(char)(c+32)	;
			}
			else {
				s1=s1+c;
			}
		}
		System.out.println(s1);
		
	}

}
