package P1;
import java.lang.*;
public class student{
	public String name;
	private String rollno;
	String branch;
	protected String grade;
	public student(String name, String rollno, String branch, String grade) {
		this.rollno=rollno;
		this.name=name;
		this.branch=branch;
		this.grade=grade;
	}
	public void show(){
		System.out.println("Name: "+name);
		System.out.println("Roll No: "+rollno);
		System.out.println("Branch: "+branch);
		System.out.println("Grade: "+grade);
	}
	 public static void main(String args[]) {
        student s = new student("Mehamuda", "25AG1A66I1", "CSM", "C");
        s.show();
	 }
}