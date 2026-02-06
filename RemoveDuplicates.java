import java.util.Scanner;

public class RemoveDuplicates {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String : ");
		String str =sc.next();
		char ch;
		String str1="";
		
		for(int i=0;i<str.length();i++) {
			ch=str.charAt(i);
			
			if(str.indexOf(ch)!= i)
				continue;
			
			str1+=ch;
			
		}
		System.out.println("String After Removing Duplicates : " + str1);
	}

}
