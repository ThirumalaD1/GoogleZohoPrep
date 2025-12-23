package Day3;

public class LogicalOperators {
public static void main(String[] args) {
	//Logical operators && || !
	
	int a=40, b=20, c=10,d=5;
	
	
	System.out.println(a);
	//and
	System.out.println((a>b)&&(c>d)); //true && true -> true
	System.out.println((a<b)&&(c>d)); //false && true -> false
	
	//OR
	System.out.println((a<b)||(c>d)); //false && true -> true
	
	// !
	System.out.println(!(a>b)); // true ->false
	System.out.println(!(a<b)); // false ->true
	
}
}
