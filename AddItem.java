// 4. Add Item to Object Inside Method
// Create a class Box with an ArrayList<String> items. 
// Write a method that adds an item "Pen" to the list inside a method. 
// Does the change persist?

import java.util.*;
class Box{
	ArrayList<String> items = new ArrayList<String>();
Box(){
	items.add("Pencil");
	}
}
class AddItem{
	public static void addItem(Box b){
		b.items.add("Pen"); 
	}
public static void main(String args[]){
	Box box = new Box();
	box.items.add("Eraser");
	addItem(box);
	System.out.println("ArrayList:" + box.items);
	}
}