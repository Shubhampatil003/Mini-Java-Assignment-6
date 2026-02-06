import java.util.Scanner;

public class CharacterFrequency {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter String : ");
		String str=sc.next();
		int count;
		char ch;
		for(int i=0;i<str.length();i++) {
			ch=str.charAt(i);
			
			if(str.indexOf(ch)!=i)
				continue;
			
			count=0;
			for(int j=i;j<str.length();j++) {
				if(ch==str.charAt(j)) {
					count++;	
				}
						
			}
			System.out.println("frequency of " + ch +" is : " + count);
			
		}
		

	}

}
