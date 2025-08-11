class A{
String name = "Amitabh Bacchan";
void m1(){
System.out.println("parent method");
}
}
class B extends A{
String name = "Abhishek Bacchan";
void m1(){
System.out.println(super.name);
}
}
class Demo{
public static void main(String args[]){
B b = new B();
b.m1();
}
}