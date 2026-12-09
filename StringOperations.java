
public class StringOperations {

	public static void main(String[] args) {
		
			
		String s= "Arushi Vijay Yaraganavi";
		
		System.out.println(s);
		
		 String[] Splitedvalue =s.split("Vijay");
		System.out.println(Splitedvalue[0]);
		System.out.println(Splitedvalue[1]);
		System.out.println(Splitedvalue[1].trim( ));
		
		/*for (int i=0;i<s.length();i++)
		{
			System.out.println(s.charAt(i));
		}*/
		
		
		for(int j= s.length()-1  ;j>= 0;j--)
		{
			System.out.println(s.charAt(j));
		}
		

	}

}
