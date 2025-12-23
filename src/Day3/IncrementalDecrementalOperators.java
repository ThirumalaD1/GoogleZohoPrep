package Day3;

public class IncrementalDecrementalOperators {
	
	public static void main(String[] args) {
		//Incremental oprators ++ --
		int a=8;
		/*
		a=a+1;
		System.out.println(a); //normal expression
		a++; // Incremental operator
		System.out.println(a++); 
		
		//Postincremental 
		int res=a++; //it will first assign the a to res and do the incremental operation so it will give result as 9
		System.out.println(res); 
		//but if u print a alone u get the right value
		System.out.println(a);
		
		//pre incremental operator
		int res=++a; //it will first do the increment and assign the value to the variable
		System.out.println(res); //9
		*/
		
		//Decremental operator
		int b=10;
		/*b=b-1; //normal expression
		System.out.println(b);
		
		b--; // decremental operation
		System.out.println(b); //9
		
		//post decremental
		int res=b--; // it will first assign the b to res and do the decremental operation so it will give result as 10
		System.out.println(res);//10
       //but if u print the b value then u will get the right value
		System.out.println(b);//9
		*/
		
		// pre decremental operator
		int res= --b; // //it will first do the decrement and assign the value to the variable
				System.out.println(res); //9
		
		
		
		
		
		
		
	}
	

}
