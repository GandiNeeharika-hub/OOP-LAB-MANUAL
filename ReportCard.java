import java.util.Scanner;
public class ReportCard {
    public static void main(String[] args) {
        Scanner ReportCard = new Scanner(System.in);
        System.out.println("Name : Gandi Neeharika");
        System.out.println("Roll Number : AV.SC.U4CSE26104");
        System.out.println("Section : CSE B ");
        System.out.print("Enter the Full name of the student: ");
        String Name = ReportCard.nextLine();
        System.out.print("Enter the roll number of the student: ");
        String rollNumber = ReportCard.nextLine();
        System.out.print("Enter the marks obtained in subject 1: ");
        double subject1 = ReportCard.nextDouble();
        System.out.print("Enter the marks obtained in subject 2: ");
        double subject2 = ReportCard.nextDouble();
        System.out.print("Enter the marks obtained in subject 3: ");
        double subject3 = ReportCard.nextDouble();
        double totalMarks = subject1+ subject2 + subject3;
        double percentage = (totalMarks / 300) * 100;
        if(subject1 >= 0 && subject1 <= 100 && subject2 >= 0 && subject2 <= 100 && subject3 >= 0 && subject3 <= 100){
            String grade;
             if (percentage >= 35){
                grade = "Pass";
            } else {
                grade = "Fail";}
            System.out.println("-----Report Card-----");
            System.out.println("Student Name: " + Name);
            System.out.println("Roll Number: " + rollNumber);
            System.out.printf("Total Marks: %.2f\n", totalMarks);
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Grade: " + grade);}
        else{
            System.out.println("Invalid marks entered. Please enter marks between 0 and 100.");}
        ReportCard.close();
    }}
