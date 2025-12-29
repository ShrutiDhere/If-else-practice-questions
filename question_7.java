// 7) Accept Two Numbers and print which number is nearest to 100

package practice_questions;

public class question_7 {
   public static void main(String[] args) {
	int a =91,b=99;
	int Distance1,Distance2;
	if(a>100) {
		System.out.println(Distance1=100-a);
	}else {
		System.out.println(Distance1=a-100);
	}if(b>100) {
		System.out.println(Distance2=100-b);
	}else {
		System.out.println(Distance2=b-100);
	}
	if(Distance1>Distance2) {
		System.out.println(a + " = Is Near to 100 , = " + Distance1 );
	}else if(Distance1<Distance2) {
		System.out.println(b + " = Is Near to 100 , = " + Distance2 );
	}else {
		System.out.println("Both Numbers are equal");
	}
}
}
