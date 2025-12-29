// 8) Accept the Cost price and Selling price :
// Print - Profit , Loss , No Profit , No Loss. 

package practice_questions;

public class question_8 {
   public static void main(String[] args) {
	 int Cost_price = 200 ;
	 int Selling_price = 150;
	  int Profit = Selling_price - Cost_price;
	  int Loss = Cost_price - Selling_price;
	  if(Selling_price>Cost_price) {
		  System.out.println("The profit = " + Profit + " , No loss ");
	  } else {
		  System.out.println("The Loss = " + Loss + " , No Profit ");
	  }
}
}
