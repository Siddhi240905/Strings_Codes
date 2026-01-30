import java.util.*;
class StringDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("str1 = ");
		String str1 = sc.nextLine();
		System.out.println("str2 = ");
		String str2 = sc.nextLine();
		
		if(str1.compareTo(str2)==0){
			System.out.println("true");
		}else{
			System.out.println("false");
		}	
	}
}
