import java.util.*;
class StringDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
	
		String str = sc.next();

		StringBuffer sb = new StringBuffer(str);

		sb.reverse();

		String str3 = sb.toString();
		if(str3.compareTo(str)==0){
			System.out.println("Palindrome");
		}else{
			System.out.println("Not a palindrome");
		}
	}
}
			
