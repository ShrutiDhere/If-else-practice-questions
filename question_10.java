// 10) Accept a month number (1-12) and check if it belongs to summer
// rainy,or winter season.

package practice_questions;

public class question_10 {
     public static void main(String[] args) {
	   int Month = 7;
	   if(Month>=1 && Month<=4) {
		   System.out.println("The Month " + Month + " = , It is Summer Season ");
	   }else if(Month>=5 && Month<=8) {
		   System.out.println("The Month " + Month + " = , It is Rainy Season ");
	   }else if(Month>=9 && Month<=12) {
		   System.out.println("The Month " + Month + " = , It is Winter Season ");
	   }else {
		   System.out.println(" Not Matched , Invalid Input");
	   }
	}
}
