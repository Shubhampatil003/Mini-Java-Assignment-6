import java.util.Scanner;

public class RemoveSpace {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String :");
		String str=sc.nextLine();
		char ch;
		String str1="";
		for(int i=0;i<str.length();i++) {
			ch=str.charAt(i);
			
			if(ch==' ')
				continue;
			
			str1+=ch;
		}
		System.out.println("String After Removing Spaces : " + str1);

	}

}
