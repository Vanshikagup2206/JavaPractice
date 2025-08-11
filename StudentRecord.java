// String , StringBuilder and StringBuffer

// String
// ::immutable >> once create and value can not be changed 

// String str = "Hello java class"
// String str = "Hello,java,class"
// String str2 = new String("Hello");

	// 1. length() :: length of String
	// 2. charAt(int indexNumber); 
	// example:: str.charAt(2);// l
	// example:: str.charAt(0);// H
	// example:: str.charAt(5);// ArrayIndexOutOfBoundsException
	
	// 3. subString(int beginIndex);
		// str.subString(4);//java class
	// subString(int beginIndex,lastIndex);
		// str.subString(4,10);//java
	// java.util.Date date = new java
	// WAP to create a Digital Watch
	// \r :: escape sequance cursor move to begning of line 
	
	// 4.toUpperCase() / toLowerCase()
	// 5. trim();
	// 6. equals() equalIgnoreCase() :: compare two strings
	// 7. concat(String s);
	// 8. replace(char old, char new);
	// 9. indexOf(char);
	// 10.split(String regex);
	// str.split(" ") //
	// str.split(",") //
	
// #####2. StringBuilder  (not safe Thread)
	// Mutable :: you can change the content without creating any object
	
	// 1.append(String s) :: Adds String at end
	// 2.insert(int setPos, String s); :: insert at position
	// 3. replace(int start, int end, String s) 
	// 4. delete(int start , int end)
	// 5. reverse();
	// 6. toString :: converts to String
	// 7. setCharAt(int index, char c);
	// 8. length();


// ##### 3. StringBuffer 
// Similar to StringBuilder (mutable) :: thread safe.
// common methods used in StringBuffer
// StringBuffer sb = new StringBuffer("Hello class");


// UseCase******************************
	// String :: fixed value string
	// StringBuilder :: String modifications (Single thread)
	// StringBuffer :: String modifications (Multi thread)
	
	// Task 9 ::
// System.out.println("\n====== Student Record Management ======");
            // System.out.println("1. Add Student"); // 101 101 alreaddy exist
            // System.out.println("2. Display All Students");
            // System.out.println("3. Search by Roll Number");
            // System.out.println("4. Update Student");
            // System.out.println("5. Delete Student");
            // System.out.println("6. Exit"); //System.exit();
	
import java.util.Scanner;

class Student {
    int roll;
    String name;
    String course;
    int marks;

    Student(int roll, String name, String course, int marks) {
        this.roll = roll;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll: " + roll + "\tName: " + name + "\tCourse: " + course + "\tMarks: " + marks);
    }
}

public class StudentManagement {
    static Student[] students = new Student[100]; // max 100 students
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== Student Record Management ======");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search by Roll Number");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    updateStudent(sc);
                    break;
                case 5:
                    deleteStudent(sc);
                    break;
                case 0:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
        sc.close();
    }

	static void addStudent(Scanner sc) {
		System.out.print("Enter Roll No: ");
		int roll = sc.nextInt();
		sc.nextLine();

		// Check for duplicate
		for (int i = 0; i < count; i++) {
			if (students[i].roll == roll) {
				System.out.println("Student with this roll number already exists!");
				return;
			}
		}

		System.out.print("Enter Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Course: ");
		String course = sc.nextLine();

		System.out.print("Enter Marks: ");
		int marks = sc.nextInt();

		students[count++] = new Student(roll, name, course, marks);
		System.out.println("Student Added Successfully!");
	}


    static void displayAll() {
        System.out.println("\n--- Student List ---");
        if (count == 0) {
            System.out.println("No students found.");
        } else {
            for (int i = 0; i < count; i++) {
                students[i].display();
            }
        }
    }

    static void searchStudent(Scanner sc) {
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].roll == roll) {
                System.out.println("Student Found:");
                students[i].display();
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student Not Found!");
    }

    static void updateStudent(Scanner sc) {
        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (students[i].roll == roll) {
                System.out.print("Enter New Name: ");
                students[i].name = sc.nextLine();

                System.out.print("Enter New Course: ");
                students[i].course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                students[i].marks = sc.nextInt();

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static void deleteStudent(Scanner sc) {
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].roll == roll) {
                // shift remaining students
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                count--;
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }
}