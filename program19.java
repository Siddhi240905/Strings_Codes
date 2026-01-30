import java.util.*;
class StringDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string : ");
		String str1 = sc.nextLine();

		System.out.println("Enter the substring to check : ");
		String str2 = sc.next();
		str1.substring(5,12);

		System.out.println("The sentence contains the substring "+str2);	
	}
}
