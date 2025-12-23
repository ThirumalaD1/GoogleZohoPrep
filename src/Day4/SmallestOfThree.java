package Day4;

public class SmallestOfThree {
public static void main(String[] args) {
	int a=20,b=10,c=15;
	
	if (a<b && a<c) {
		System.out.println("A is the smallest");
	}else if(b<c && b<a) {
		System.out.println("B is the smallest");
	}else {
		System.out.println("C is the smallest");
	}
	
}
}
