import java.util.Scanner;
public class Restaurant{
    public static void main(String[] args) {
    Scanner Restaurant = new Scanner(System.in);
    System.out.println("Name : Gandi Neeharika");//using println to print in separate lines
    System.out.println("Roll Number : AV.SC.U4CSE26104");
    System.out.println("Section : CSE B ");
    //using only print instead of println to take input in the same line
    System.out.print("Enter name of the Restarant: ");
    String restaurant  = Restaurant.next();
    System.out.print("Enter the total Bill Amount:");
    double bill = Restaurant.nextDouble();
    if(bill>0){
    System.out.print("Enter the tip percentage:");//without ln
    double tip_Percentage = Restaurant.nextDouble();
    System.out.print("Enter the no of people:");
    int numberOfPeople = Restaurant.nextInt();
    double tip_Amount = bill * tip_Percentage / 100;
    double totalAmount = bill + tip_Amount;
    double amountPerPerson = totalAmount / numberOfPeople;
    System.out.println("-----Restaurant Receipt-----");
    System.out.println("-----"+restaurant+" Restaurant"+"-----");
    System.out.printf("Bill Amount:%.2f\n", bill);//formatted output
    System.out.printf("Tip Percentage: %.2f%%\n", tip_Percentage);
    System.out.printf("Tip Amount: %.2f\n", tip_Amount);
    System.out.printf("Total Amount: %.2f\n", totalAmount);
    System.out.printf("Number of People: %d\n", numberOfPeople);
    System.out.printf("Amount Per Person: %.2f\n", amountPerPerson);
    }
    else{
        System.out.println("Invalid Bill Amount. Please enter a positive value.");
    }
    Restaurant.close();
    }
}