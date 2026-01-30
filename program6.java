class StringDemo{
	public static void main(String[] args){
		String str = "Java";
		StringBuffer sb = new StringBuffer(str);
		sb.reverse();
		sb.toString();
		System.out.println("Output : "+sb);
	}
}
