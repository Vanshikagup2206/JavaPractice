// 7. Pass Object and Change Nested Object
// Create class Library with a field Book book, 
// and Book has title. Pass a Library object to a method and change the book's title. 
// Does it affect the original?

class Library{
	Book book = new Book();
class Book{
	String title;
	}
}
public class NestedObject{
	public static void nestedObject(Library lib){
		lib.book.title = "Flamingo";
}
public static void main(String args[]){
	Library lib2 = new Library();
	nestedObject(lib2);
	System.out.println("Title:" + lib2.book.title);
	}
}