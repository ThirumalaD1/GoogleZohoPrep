package Day4;

public class SwitchCaseDemo {
public static void main(String[] args) {
	//we use switch case to optimise the code that mean writing the code in fewer lines instead of many
	
	int weekno=11;
	
switch(weekno) {
case 1: System.out.println("Sunday"); break; // we use break to stop the loop if the condition is matched otherwise it will execute all the code once the condition is satisfied
case 2: System.out.println("Monday"); break;
case 3: System.out.println("Tuesday"); break;
case 4: System.out.println("Wednesday");break;
case 5: System.out.println("Thursday");break;
case 6: System.out.println("Friday"); break;
case 7: System.out.println("Saturday"); break;
default: System.out.println("Invalid weekno");

}
	
	
	
}
	
}
