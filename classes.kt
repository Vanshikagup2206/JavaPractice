// 1. Create a Product class with properties id, name, and price. Write a method to display product details. 
// Then, create two different objects and show their data.

// class Product{
//     var id: Int = 0;
//     var name: String = "";
//     var price: Double = 0.0;
//     fun display(id: Int, name: String, price: Double){
//         println("Id: $id Name: $name Price: $price")
//     }
// }
// fun main(){
//     val obj1 = Product()
//     obj1.display(1,"A",20.5)
//     val obj2 = Product()
//     obj2.display(2,"B",40.5)
// }

// 2. Design a Temperature class that takes input in Celsius and converts it to Fahrenheit using a method.

// class Temperature{
//     fun convertor(temp: Double){
//         val fahrenheit = ((9.0/5) * temp) + 32
//         println("Temperature in F: $fahrenheit")
//     }
// }
// fun main(){
//     val temp = Temperature()
//     temp.convertor(100.0)
// }

// 3. Create a BankAccount class with deposit and withdraw methods. Use conditions to prevent overdrawing.

// class BankAccount {
//     private var balance: Double = 0.0

//     fun deposit(amount: Double) {
//         if (amount > 0) {
//             balance += amount
//             println("Deposited ₹$amount. Current balance: ₹$balance")
//         } else {
//             println("Invalid deposit amount")
//         }
//     }

//     fun withdraw(amount: Double) {
//         if (amount <= 0) {
//             println("Invalid withdrawal amount")
//         } else if (amount > balance) {
//             println("Insufficient balance. Withdrawal denied.")
//         } else {
//             balance -= amount
//             println("Withdrew ₹$amount. Remaining balance: ₹$balance")
//         }
//     }
// }

// fun main() {
//     val myAccount = BankAccount()

//     myAccount.deposit(1000.0)
//     myAccount.deposit(-1000.0)
//     myAccount.withdraw(300.0)
//     myAccount.withdraw(800.0) 
// }

// 4. Create a class Rectangle with constructor parameters length and width. Add a function to compute area and perimeter.

// class Rectangle{
//     var length: Double = 0.0
//     var breadth: Double = 0.0
//     constructor(length: Double, breadth: Double){
//         this.length = length
//         this.breadth = breadth
//     }
//     fun area(){
//         val area = length * breadth
//         println("Area: $area")
//     }
//     fun perimeter(){
//         val perimeter = 2 * (length + breadth)
//         println("Perimeter: $perimeter")
//     }
// }

// fun main(){
//     val rectangle = Rectangle(10.0,15.5)
//     rectangle.area()
//     rectangle.perimeter()
// }

// 5. Implement a Book class with a primary constructor. Add a showDetails() method.
//  Use default values in the constructor for optional parameters.

// class Book(var title: String = "", var author: String = ""){
//     fun showDetails(){
//         System.out.println("Title: $title Author: $author")
//     }
// }

// fun main(){
//     val book = Book("Flamingo", "XYZ").showDetails()
// }

// 6. Create a Student class with name, marks, and a method grade() that returns the grade based on marks using logic.

// class Student{
//     var name = ""
//     var marks = 0
//     constructor(name: String, marks: Int){
//         this.name = name
//         this.marks = marks
//     }
//     fun grade(){
//         if(marks < 90 && marks > 80)
//         println("A")
//         else if(marks < 80 && marks > 70)
//         println("B")
//         else if(marks < 70 && marks > 50)
//         println("B")
//         else if(marks < 50 && marks > 40)
//         println("D")
//         else
//         println("Fail")
//     }
// }

// fun main(){
//     val student = Student("Abc", 60)
//     student.grade()
// }

// 7. Create a Counter class with an internal count variable. Use function chaining to increment the counter.

// class Counter{
//     var count = 0
//     fun increment(): Counter{
//         count++
//         return this
//     }
//     fun show(): Int{
//         return count
//     }
// }

// fun main(){
//     val counter = Counter()
//     println(counter.increment().increment().increment().show())
// }

// 8. Create a Movie class using secondary constructors. Show how to overload constructors with different parameter sets.

// class Movie{
//     var name = ""
//     var director = ""
//     var budget = 0.0
//     constructor(name: String, director: String){
//         this.name = name
//         this.director = director
//         println("Name: $name Director: $director")
//     }
//     constructor(name: String, director: String, budget: Double){
//         this.name = name
//         this.director = director
//         this.budget = budget
//         println("Name: $name Director: $director Budget: $budget")
//     }
// }

// fun main(){
//     Movie("XYZ", "ABC", 300000.0)
//     Movie("PQR", "LMN")
// }

// 9. Write a class Circle with a radius and a function to calculate area. Use init block to print radius.

// class Circle(var radius: Double){
//     init{
//         println("Radius: $radius")
//     }
//     fun area(){
//         println("Area: ${3.14 * radius * radius}")
//     }
// }

// fun main(){
//     val circle = Circle(9.8)
//     circle.area()
// }

// 10. Create a class Laptop with brand and RAM.
//  Use this keyword to distinguish local and instance variables inside a method setSpecs().

// class Laptop{
//     var brand = ""
//     var ram = 0
//     fun setSpecs(brand: String, ram: Int){
//         this.brand = brand
//         this.ram = ram
//     }
//     fun showSpecs() {
//         println("Brand: $brand, RAM: $ram GB")
//     }
// }

// fun main(){
//     val laptop = Laptop()
//     laptop.setSpecs("HP", 16)
//     laptop.showSpecs()
// }

// 11. Create a class Employee with properties name, baseSalary, 
// and a function to calculate bonus based on experience years (passed as a parameter).

// class Employee{
//     var name = ""
//     var baseSalary = 20000
//     fun calculateBonus(experienceYears: Int): Int{
//         if(experienceYears > 10)
//         baseSalary += 50000
//         else if(experienceYears > 5 && experienceYears < 10)
//         baseSalary += 20000
//         else if(experienceYears > 2 && experienceYears < 5)
//         baseSalary += 10000
//         else
//         baseSalary = baseSalary
//         return baseSalary
//     }
// }

// fun main(){
//     val employee = Employee() 
//     println(employee.calculateBonus(6))
// }

// 12. Design a TicketBookingSystem class with a static variable availableSeats (use companion object). 
// Each booking reduces the available seats.

// class TicketBookingSystem {

//     fun bookTickets(seats: Int) {
//         if (seats <= availableSeats) {
//             availableSeats -= seats
//             println("$seats tickets booked successfully. Seats left: $availableSeats")
//         } else {
//             println("Booking failed. Only $availableSeats seats available.")
//         }
//     }

//     companion object {
//         var availableSeats: Int = 10  
//     }
// }

// fun main() {
//     val user1 = TicketBookingSystem()
//     user1.bookTickets(4)

//     val user2 = TicketBookingSystem()
//     user2.bookTickets(3)

//     val user3 = TicketBookingSystem()
//     user3.bookTickets(5) 
// }


// 13. Build a MathUtility class where all methods like factorial, fibonacci, etc., are written inside a companion object.

// class MathUtility{
//     companion object{
//         fun factorial(n: Int): Int{
//             if(n == 0 || n == 1)
//             return 1
//            	return (n * factorial(n-1)) 
//         }
//         fun fibonacci(n: Int): Int{
//             if(n == 1)
//             return 0
//             else if(n == 2)
//             return 1
//             return fibonacci(n-1) + fibonacci(n-2)
//         }
//     }
// }

// fun main(){
//     val fact = MathUtility.factorial(5)
//     val fib = MathUtility.fibonacci(6)
//     println("Factorial of 5: $fact")    
//     println("6th Fibonacci number: $fib") 
// }

// 14. Design a class Vehicle that has an open function start(). 
// Create subclasses Car and Bike that override it and add custom messages.

// open class Vehicle{
//     open fun start(){
//         println("Parent class start")
//     }
// }
// class Car: Vehicle(){
//     override fun start(){
//         println("Car class start")
//     }
// }
// class Bike: Vehicle(){
//     override fun start(){
//         println("Bike class start")
//     }
// }

// fun main(){
//     val car = Car()
//     car.start()
//     val bike = Bike()
//     bike.start()
// }

// 15. Create a class Calculator with method overloading for add() that works with two integers, three integers, and two doubles.

// class Calculator{
//     fun add(a: Int, b: Int): Int{
//     	return a+b
//     }
//     fun add(a: Int, b: Int, c: Int): Int{
//     	return a+b+c
//     }
//     fun add(a: Double, b: Double): Double{
//     	return a+b
//     }
// }

// fun main(){
//     val calculator = Calculator()
//     println(calculator.add(1,2))
//     println(calculator.add(2,3,4))
//     println(calculator.add(2.5,9.8))
// }

// 16. Create a class User with a private constructor and a factory method inside a companion object. 
// Show how object creation is restricted and handled through the factory method.

// 17. Write a class Account with properties accountHolder and balance. 
// Add validation in the constructor using the init block to ensure balance >= 0.

// class Account(val accountHolder: String, val balance: Double){
//     init{
//         if(balance > 0){
//             println("Account created for $accountHolder with balance ₹$balance")
//         }else{
//             println("Invalid")
//         }
//     }
// }

// fun main(){
//     Account("Abc", 5000.0)
//     Account("Abc", 0.0)
// }

// 18. Design a School class with a nested class Student. Demonstrate how to instantiate Student from outside the School class.

// class School {
//     class Student(val name: String, val rollNo: Int) {
//         fun showDetails() {
//             println("Student Name: $name, Roll No: $rollNo")
//         }
//     }
// }

// fun main() {
//     val student = School.Student("Ananya", 12)
//     student.showDetails()
// }

// 19. Create a class Shape with a method draw(). Override it in Circle, Rectangle, and Triangle. Call these using polymorphism.

// open class Shape{
//     open fun draw(){
//         println("Draw shape")
//     }
// }
// class Circle: Shape(){
//     override fun draw(){
//         println("Drawing circle")
//     }
// }
// class Rectangle: Shape(){
//     override fun draw(){
//         println("Drawing rectangle")
//     }
// }
// class Triangle: Shape(){
//     override fun draw(){
//         println("Drawing triangle")
//     }
// }

// fun main(){
    
// }

// 20. Create a Singleton object Database that tracks the number of connections using a count variable.
//  Create a function connect() that increments and prints the count.

// 1. Class and Object: Method Overloading and Access Control
// Q1:
// Create a class Transaction with multiple overloaded process() methods:
// One for cash transactions
// One for card transactions
// One for UPI transactions
// Use different parameter lists to overload.
// Demonstrate which method is called during different invocations.
// Restrict one method using private and explain access issues.

// class Transaction{
//     var type = ""
//     fun process(type: String, amount: Double){
//         println("$type transaction processing")
//     }
//     private fun process(type: String, pin: Int, amount: Double){
//         println("$type transaction processing")
//     }
//     fun process(type: String, upiId: Int){
//         println("$type transaction processing")
//     }
//     fun access(){
//         process("Card", 8756, 1000.0)
//     }
// }

// fun main(){
//     val transaction = Transaction()
//     transaction.process("Cash", 2000.0)
//     transaction.access()
//     transaction.process("UPI", 498349)
// }

// 2. Constructor Logic with init and Secondary Constructors
// Q2:
// Create a class Person that accepts name, age, and city via a primary constructor.
// Use an init block to print a greeting message when an object is created.
// Add a secondary constructor that allows creating a Person with just the name.
// Implement logic in the init block that behaves differently based on which constructor was used.

// class Person(var name: String,var age: Int, var city: String){
//     init{
//         println("$name Greetings!!")
//     }
//     constructor(name: String): this(name, 0, "")
// }

// fun main(){
//     Person("Abc", 15, "Mohali")
//     Person("Xyz")
// }

// 3. Complex this Reference in Context of Shadowed Variables
// Q3:
// Design a class Account with a constructor parameter name.
// Create a method updateName(name: String) that updates the internal property using this to resolve naming conflicts.
// Add logging in the init block and the method to trace when and how the name is updated.

// class Account(var name: String){
//     init{
//         println("$name logged in")
//     }
//     fun updateName(name: String){
//         this.name = name
//         println("Updated name $name")
//     }
// }
// fun main(){
//     val account = Account("Xyz")
//     account.updateName("Abc")
// }

// 4. Protected Inheritance and Property Access
// Q4:
// Define a class Employee with a protected property employeeId and a method to display it.
// Create a subclass Manager and demonstrate access to the employeeId.
// Try accessing employeeId from outside the class and explain the compiler error.

// open class Employee{
//     protected var employeeId = 10
//     fun display(){
//         println(employeeId)
//     }
// }
// class Manager: Employee(){
//     fun show(){
//         println(employeeId)
//     }
// }

// fun main(){
//     val manager = Manager()
//     manager.show()
//     manager.employeeId = 15
// }

// 5. Inheritance with Overridden Properties and Lateinit
// Q5:
// Create an open class Device with an open property status.
// In a subclass Smartphone, override status using lateinit var.
// Demonstrate when UninitializedPropertyAccessException can occur and how to avoid it.

// open class Device{
//     open var status: String = "closed"
// }
// class SmartPhone: Device(){
//     override lateinit var status: String 
// }
// fun main(){
//     val device = SmartPhone()
//     device.status = "open"
//     println(device.status)
// }

// 6. Abstract Class with Multiple Abstract and Concrete Methods
// Q6:
// Create an abstract class Vehicle with abstract methods start(), stop() and a concrete method service().
// Implement a class ElectricCar that overrides all abstract methods.
// Within service(), call the overridden start() and stop() from a subclass instance.
// Explain how abstract methods can be indirectly used in concrete methods.

// abstract class Vehicle{
//     abstract fun start()
//     abstract fun stop()
//     open fun service(){
//         println("Vehicle service")
//     }
// }
// class ElectricCar: Vehicle(){
//     override fun start(){
//         println("Electric car started")
//     }
//     override fun stop(){
//         println("Electric car stopped")
//     }
//     override fun service(){
//         this.start()
//         this.stop()
//     }
// }

// fun main(){
//     val car = ElectricCar()
//     car.service()
// }

// 7. Interface Conflict Resolution in Multiple Inheritance
// Q7:
// Define two interfaces Notifier and Logger, each with a method notify(message: String) having default implementations.
// Create a class NotificationService that implements both interfaces and resolves the method conflict using proper syntax.
// Demonstrate the order of method execution and how ambiguity is resolved.

// interface Notifier{
//     fun notify(message: String){
//         println(message)
//     }
// }
// interface Logger{
//     fun notify(message: String){
//         println(message)
//     }
// }
// class NotificationService: Notifier, Logger{
//     override fun notify(message: String){
//         super<Notifier>.notify("Notifier")
//         super<Logger>.notify("Logger")
//     }
// }
// fun main(){
//     val notify = NotificationService()
//     notify.notify("Hello")
// }

// 8. Data Class with Custom Equals and HashCode
// Q8:
// Create a data class Record(val id: Int, val data: String).
// Override equals() and hashCode() to compare only the id.
// Demonstrate storing the records in a HashSet and show how the overridden logic affects uniqueness.


// 9. Singleton Object with Internal State and Thread Simulation
// Q9:
// Implement a singleton object ConfigLoader with:
// A loadConfig() method
// A mutable property isLoaded
// Simulate a multi-threaded call to loadConfig() and ensure the config is only loaded once.
// Explain how Kotlin's object declaration handles thread safety by default.

// 10. Companion Object with Factory Method and Private Constructor
// Q10:
// Design a class UserManager with a private constructor.
// Add a companion object that:
// Exposes a factory method createUser(name: String)
// Maintains a count of how many users were created
// Validate that objects can only be created through the companion method, and show how to maintain the count internally.
