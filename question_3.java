//3) Accept Three sides of a triangle and check whether it is valid or not
//(Sum of any two sides > third side)

package practice_questions;

public class question_3 {
 public static void main(String[] args) {
	int First_side=80;
	int second_side=80;
	int Third_side=20;
	int sum1 =First_side+second_side;
	int sum2 =second_side+Third_side;
	int sum3 =First_side+Third_side;


	if(First_side+second_side>Third_side){
		System.out.println("It is valid Traingle , sum of 1st & 2nd side = " + sum1 + " , which is Less than Third side = " + Third_side );
	}else if(second_side+Third_side>First_side) {
		System.out.println("It is valid Traingle , sum of 2nd & 3rd side = " + sum2 + " , which is Less than First side = " + First_side);
	}else if(Third_side+First_side>second_side) {
		System.out.println("It is valid Traingle , sum of 3rd & 1st side = " + sum3 + " , which is Less than Second side = " + second_side);
	}else {
		System.out.println("Not Valid Traingle");
	}
}
}
