// 6) Accept time in 24 hour format and print:
// 0-11 = Good morning
// 12-16 = Good Afternoon
// 17-20 = Good Evening
// 21-23 = good Night

package practice_questions;

public class question_6 {
    public static void main(String[] args) {
		int Time=14;
		if(Time>=0 && Time<=11) {
			System.out.println("Time is = " + Time + " AM , Good Morning ");
		}else if(Time>=12 && Time<=16) {
			System.out.println("Time is = " + Time + " PM , Good Afternoon");
		}else if(Time>=17 && Time<=20) {
			System.out.println("Time is = " + Time + " PM , Good Evening ");
		}else if(Time>=21 && Time<=23) {
			System.out.println("Time is = " + Time + " PM , Good Night ");
		}else {
			System.out.println("Invalid Output ");
		}
	}
}
