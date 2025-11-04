import java.util.Scanner ;
public class StudentGradeCalculator 
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);


//1. This code is about input students details such as (Student Name, Student ID and Student Course).

        System.out.println("<----- STUDENT DETAILS ----->");
		
		System.out.print("STUDENT NAME: ");
		String name = input.nextLine();
		
		System.out.print("STUDENT ID: ");
	    String id = input.nextLine();
		
		System.out.print("STUDENT COURSE: ");
		String course = input.nextLine();
		
	    
	
//2. This code is about input list of subjects that taken by the students to refer their marks.		
		
		System.out.println("\n<---------- LIST OF SUBJECTS ---------->");
	   
	    System.out.print("SUBJECT 1: ");
	    String Subject1 = input.nextLine();
	    
	    System.out.print("SUBJECT 2: ");
	    String Subject2 = input.nextLine();
	    
	    System.out.print("SUBJECT 3: ");
	    String Subject3 = input.nextLine();




//3. This code is about input marks in each subject for the students. 		
		
		System.out.println("\n<---------- ENTER MARKS FOR SUBJECTS ---------->");
		
		System.out.print("SUBJECT 1: ");
		double Subject1Marks = input.nextDouble();
		
		System.out.print("SUBJECT 2: "); 
		double Subject2Marks = input.nextDouble();
		
		System.out.print("Subject 3: ");
		double Subject3Marks = input.nextDouble();
		

		
//4.This code is about input students grade and status based on their marks.
//5.Calculation of total marks and average marks are implemented. 
		 System.out.println("\n<---------- STUDENT GRADE AND STATUS ---------->");
		 
		 double TotalMarks = Subject1Marks + Subject2Marks + Subject3Marks;
		 double AverageMarks = TotalMarks / 3;
		 
		 char grade;
		 String status;
		 if (AverageMarks >= 80 && AverageMarks <= 100) {
		    grade = 'A';
		    status = "Excellent";
		    System.out.println("Grade: A");
		    System.out.println("Status: Excellent");
		    }
		    
		 else if (AverageMarks >= 70 && AverageMarks <= 79) {
		    grade = 'B';
		    status = "Good";
		     System.out.println("Grade: B"); 
		     System.out.println("Status: Good");
		    }
		    
		 else if (AverageMarks >= 60 && AverageMarks <= 69) {
		    grade = 'C';
		    status = "Pass";
		   System.out.println("Grade: C");
		   System.out.println("Status: Pass");
		   }
		  
		  else if (AverageMarks >= 40 && AverageMarks <= 59) {
		    grade = 'D';
		    status = "Pass";
		   System.out.println("Grade: D");
		   System.out.println("Status: Pass");
		  }
		  
		  else
		  
		   { grade = 'F';
		     status = "Fail";
		   System.out.println("Grade: F"); 
		   System.out.println("Status: Fail");
		   }
		    
     	
     	
     	
     	System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");	
		
	//6. This code is created to display students results in arranged order. 
	//7. Students name, ID and course are printed again.
	//8. The list of subjects taken by the students are printed again.
	//9. The marks for each subjects are printed again.
	//10. Moreover, the total marks and average marks are calculated and printed for students to see thier achievements. 
	//11. Lastly, based on students total marks and average marks, the grades and status are given to the students as their achievement. 
	
	
		System.out.println("\n<<---------------- Student Result ------------->>");
		
		System.out.println("\nStudent Name: " + name);
	    System.out.println("Student ID: " + id);
	    System.out.println("Student Course: " + course);
	    
	    System.out.println("\nSubject 1: " + Subject1);
		System.out.println("Subject 2: " + Subject2);
		System.out.println("Subject 3: " + Subject3);
		
		System.out.println("\nSubject 1 Marks: " + Subject1Marks);
		System.out.println("Subject 2 Marks: " + Subject2Marks);
		System.out.println("Subject 3 Marks: " + Subject3Marks);
		
		System.out.println("------------------------");
		
		System.out.printf("\nTotal Marks: %.2f%n ", TotalMarks);
        System.out.printf("Average Marks: %.2f%n", AverageMarks);
        System.out.println("Final Grade: " + grade);
        System.out.println("Status: " + status);
        
        System.out.println("------------------------");
	}
}