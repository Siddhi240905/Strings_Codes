class StringDemo{
	public static void main(String[] args){
		String str1 = "String";
		StringBuffer sb1 = new StringBuffer(str1);

		sb1.reverse();
		sb1.toString();

		String str2 = "Buffer";
		StringBuffer sb2 = new StringBuffer(str2);

		sb2.reverse();
		sb2.toString();

		System.out.println("Reverse string is : "+sb1+" "+ sb2);
	}
}
