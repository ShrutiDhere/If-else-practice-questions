// 9) Accept Age and Gender:
//If Age >60 and gender = 'F' - Senior women Citizen
//If Age >60 and gender = 'M' - Senior man Citizen
//Else - Are not a Senior Citizen


package practice_questions;

public class question_9 {
   public static void main(String[] args) {
	int age=97;
	char gender= 'F';
	
	
	if(age>=60 && gender=='F') {
		System.out.println("Age = " + age + " ,  Senior Women Citizen ");
	}else if(age>=60 && gender=='M') {
		System.out.println("Age = " + age + " ,  Senior Man Citizen ");
	}else {
		System.out.println("Not a Senior Citizen ");
	}
}
}
