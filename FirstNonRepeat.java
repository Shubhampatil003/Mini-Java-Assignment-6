import java.util.Scanner;

public class FirstNonRepeat {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String :");
		String str=sc.next();
		char ch;
		
		for(int i=0;i<str.length();i++) {
			ch=str.charAt(i);
			
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				System.out.println("1st Non-repeating element is : " + ch);
				break;
				
			}
		}
		
		

	}

}
