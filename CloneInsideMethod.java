// 6. Clone Inside Method
// Create an object of class Book and inside a method, 
// clone it and change the cloned object's data. 
// Does the original object reflect changes?

class Book implements Cloneable{
	String title;
	
	public Book clone(){
		try{
			return (Book) super.clone();//shallow copy
		}catch(CloneNotSupportedException e){
			System.out.println("Error: " + e.getMessage());
			return null;
		}
	}
}
public class CloneInsideMethod{
	public static void cloneInsideMethod(Book b){
		Book cloned = b.clone();//cloning of original book
		cloned.title = "Update title";
	}
	public static void main(String args[]){
		Book book = new Book();
		book.title = "Old title";
		cloneInsideMethod(book);
		System.out.println(book.title);
	}
}