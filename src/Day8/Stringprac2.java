package Day8;

public class Stringprac2 {
	
	public static void main(String[] args) {
		//equals method compare the value not objects
		//but == compare the objects
		
		
		
		//case 1
		
		String s1="Thirumala";
		String s2="Thirumala";
	System.out.println(s1==s2); //true
	System.out.println(s1.equals(s2)); //true
	
	//case 2
	
	String s3=new String("Thiru");
	String s4= new String("Thiru");
	
	System.out.println(s3==s4); //false
	System.out.println(s3.equals(s4)); //true
	
	//case3
	String s5=new String("Thirumala");
	String s6 = "Thirumala"; 
	System.out.println(s5==s6);
	System.out.println(s5.equals(s6));
	
	//case 4
	String s7="Thirumala";
	String s8 = new String("Thirumala");
	String s9=s8;
	
	System.out.println(s7==s8);//false
	System.out.println(s7==s8);//false
	System.out.println(s8==s9); //true
	
	
	
	
	
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	

}
