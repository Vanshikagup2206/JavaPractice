// 3. Reset an Object's Fields
// Create a class Student with fields name and age.
// Write a method resetStudent() that sets both fields to default values.
// Check if changes reflect in main().

class Student{
	String name;
	int age;
}
public class ResetStudent{
	public static void resetStudent(Student stu){
		stu.name = "Abc";
		stu.age = 15;
	}
public static void main(String args[]){
	Student s = new Student();
	s.name = "Xyz";
	s.age = 20;
	resetStudent(s);
	System.out.println("Name:" + s.name + "Age:" + s.age);//
	}
}