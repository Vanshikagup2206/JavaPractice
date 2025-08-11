class Person{
void eat(){
System.out.println("Person is eating");
}
void walk(){
System.out.println("Person is walking");
}
}
interface Researcher{
default void research(){
System.out.println("Researching");
}
void study();
}
class Doctor extends Person implements Researcher{
void surgeon(){
System.out.println("A surgeon");
}
void gynac(){
System.out.println("A Gynac");
}
public void study(){
System.out.println("Studying");
}
}
public class Demo{
public static void main(String[] args){
Doctor doc = new Doctor();
doc.eat();
doc.walk();
doc.research();
doc.study();
doc.surgeon();
doc.gynac();
}
}
