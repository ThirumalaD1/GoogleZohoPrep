package Day7;

public class Strinprac {
public static void main(String[] args) {
	
	
	//1st way to assign value to string
	String s="Thiru";
	//2nd way
	String s1 = new String("mala");
	
	System.out.println(s);
	System.out.println(s1);
	
	//length method will return the length of the string
	System.out.println(s.length());
	
	//concat
	String s2="Welcome";
	String s3="to";
	String s4="java";
	
	System.out.println(s2.concat(s3));
	System.out.println(s2.concat(s3).concat(s4));
	
	System.out.println(s2+" "+s3+" "+s4);
	
	//trim
	String s5="    tym    ";
	System.out.println(s5);
System.out.println(s5.trim());

//char at used to print characters in string
String s6="Thirumala";
System.out.println(s6.charAt(2));  

/*contains amd these checks case sensitive
String s7="Welcome to java";
System.out.println(s7.contains("to")); //true
System.out.println(s7.contains("To java")); //false because t is caps
System.out.println(s7.contains("java to")); //false because its not in sequence
*/
//equals and equalsignorecase

String s8="Java";
String s9="Java";
String s10="java";

System.out.println(s8.equals(s9));
System.out.println(s8.equals(s10)); 
System.out.println(s8.equalsIgnoreCase(s10)); //it will ignore the case sensitives and compare the string

//replace //we can replace the single character and even sequence of character

String s11="Edho maarudhu vaanile";
System.out.println(s11.replace('a', 'o'));
System.out.println(s11.replaceAll("udhu", "Deff"));

//substring is used to extract a particular string from a whole string

String s12="Devisriprasad";
System.out.println(s12.substring(1, 7));

// uppercase and lowercase
String s13="alooo";
System.out.println(s13.toUpperCase());
String s14="THIRU";
System.out.println(s14.toLowerCase());

//split
String s15="abc@xyz";
String[] s16 = s15.split("@");
System.out.println(s16[0]);
System.out.println(s16[1]);

//Ex3  - replace()
		String amount="$15,20,55";       // output :   152055
		System.out.println(amount.replace("$", "").replace(",", ""));
		
//Ex4 - split
		String s17="abc,123@xyz";
		String[] s18 = s17.split(",");
		System.out.println(s18[0]);
		System.out.println(s18[1]);
		
		String[] s19 = s18[1].split("@");
		System.out.println(s19[0]);
		System.out.println(s19[1]);
		
		String s20="abc,123@xyz";
		String firststring = s20.split(",")[0];
		String secondstring = s20.split(",")[1].split("@")[0];
		String thirdstring = s20.split(",")[1].split("@")[1];
		System.out.println(firststring);
		System.out.println(secondstring);
		System.out.println(thirdstring);	
		
//Ex 5 -split using space
		String s21 = "hello guru";
		System.out.println(s21.split(" ")[0]);
		System.out.println(s21.split(" ")[1]);
		
		
		
		
		

		






	
	
	
	
}
	
	
}
