//Q.4
//Online Exam Report
//Class OnlineExam with:
//
//studentName, marks
//
//Logic:
//
//Pass if marks ≥ 35
//
//Task:
//
//Create array of 4 students.
//
//Show list of passed and failed students separately.

package Exam.rep;
import java.util.*;

class Student
{
	private String name;
	private int marks;
	
	public void setName(String n)
	{
		this.name=n;
	}
	public String getName()
	{
		return name;
	}
	public void setMarks(int m)
	{
	     this.marks=m;
	}
	public int getMarks()
	{
		return marks;
	}
}
class PassStud
{
	public void checkStudent(Student s[])
	{
		System.out.println("Pass student :");
		for(int i=0;i<s.length;i++)
		{
			if(s[i].getMarks() >= 35)
			{
				System.out.println("name is :"+s[i].getName() + "  "+"Marks :"+s[i].getMarks());
			
			}
		}
		System.out.println("Falied student :");
		for(int i=0;i<s.length;i++)
		{
			if(s[i].getMarks() < 35)
			{
				System.out.println("name is :"+s[i].getName() + "  "+"Marks :"+s[i].getMarks());
			
			}
		}

	}
}

public class ExamReport {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Student st[]=new Student[4];
		for(int i=0;i<st.length;i++)
		{
			st[i]=new Student();
			
			System.out.println("Enter the student name marks :");
			String name=sc.nextLine();
	     	int marks=sc.nextInt();
			sc.nextLine();
			st[i].setName(name);
			st[i].setMarks(marks);
		}
		PassStud  ps=new PassStud();
		ps.checkStudent(st);

	}

}
