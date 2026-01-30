import java.util.*;
class StringDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
	
		String str = sc.nextLine();
		
		StringTokenizer st = new StringTokenizer(str," ");
		
		while(st.hasMoreTokens()){
			System.out.println(st.nextToken());
		}
	}
}
