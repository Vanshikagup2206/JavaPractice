// List-Based Questions (1–10) 
// 1. Create a list of integers and print the square of each number using map. 

// fun main(){
//     val list = listOf(1,2,3,4)
//     println(list.map{ it * it})
// }

// 2. Create a list of names and use any to check if any name starts with the letter "A". 

// fun main(){
//     val list = listOf("Apple", "Mango")
//     for(i in list){
//     	if(i.startsWith("A")){
//             println("Starts with A")
//         }else
//         	println("Does not start with A")
//     }
// }

// 3. Create a list of ages and use all to verify if all people are above 18. 

// fun main(){
//     val list = listOf(45,8,65,77)
//     for(i in list){
//         if(i > 18)
//         	println("Above 18")
//         else
//         	println("Not above 18")
//     }
// }

// 4. Count how many marks are above 50 in a given list of marks using count. 

// fun main(){
//     val list = listOf(45,8,65,77)
//     var count = 0
//     for(i in list){
//         if(i > 50)
//         	count++
//     }
//     println("Above 50 are: $count")
// }

// 5. Create a list of salaries and calculate the total using sum. 

// fun main(){
//     val list = listOf(45,8,65,77)
//     println("Sum: ${list.sum()}")
// }

// 6. Use reduce to multiply all elements of a list [1, 2, 3, 4] and print the result. 

// fun main(){
//     val list = listOf(1,2,3,4)
//     val result = list.reduce { start, next -> start * next }
//     println("Result : $result")
// }

// 7. Given a list of strings, use filter to print only those with length greater than 3. 

// fun main(){
//     val list = listOf("abc", "xyzsks", "djddc", "njdji")
//     println(list.filter{it.length > 3})
// }

// 8. Create a list of numbers and print the reversed list using reversed(). 

// fun main(){
//     val list = listOf(1,2,3,34,5,53)
//     println(list.reversed())
// }

// 9. Sort a list of strings alphabetically using sorted() and print the result. 

// fun main(){
//     val list = listOf("Sky", "Clouds", "Rain")
//     println(list.sorted())
// }

// 10. From a list of integers with duplicates, use distinct() to print only unique elements.

// fun main(){
//     val list = listOf(2,32,34,32,45,2,10)
//     println(list.distinct())
// }
 
// Set-Based Questions (11–18) 
// 11. Create a Set of fruit names and print all elements using forEach. 

// fun main(){
//     val list = setOf("Apple", "Mango", "Strawberries", "Kiwi")
//     for(i in list){
//         println(i)
//     }
// }

// 12. Add new elements to a mutableSetOf and demonstrate that duplicates are ignored. 

// fun main(){
//     val list = mutableSetOf("Apple", "Mango", "Strawberries", "Kiwi")
//     list.add("Blue berries")
//     list.add("Apple")
//     for(i in list){
//         println(i)
//     }
// }

// 13. Check if a particular item exists in a Set using contains. 

// fun main(){
//     val list = setOf("Apple", "Mango", "Strawberries", "Kiwi")
//     if(list.contains("Apple"))
//         println("Exists")
//     else
//         println("Not exists")
// }

// 14. Find the common elements between two sets using intersect. 

// fun main(){
//     val list = setOf(1,2,3,4)
//     val list2 = setOf(3,5,2,5)
//     println("Common: ${list.intersect(list2)}")
// }

// 15. Get the union of two sets and print the result. 

// fun main(){
//     val list = setOf(1,2,3,4)
//     val list2 = setOf(3,5,2,5)
//     println("Union: ${list.union(list2)}")
// }

// 16. Remove all elements of one set from another using subtract. 

// fun main(){
//     val list = setOf(1,2,3,4)
//     val list2 = setOf(3,5,2,5)
//     println("After removing: ${list.subtract(list2)}")
// }

// 17. Count how many values in a Set<Int> are divisible by 5 using count. 

// fun main(){
//     val list: Set<Int> = setOf(4,10,5,20)
//     println(list.count{it % 5 == 0})
// }

// 18. Use map on a Set<Int> to return their cubes and print the new Set. 

// fun main(){
//     val list: Set<Int> = setOf(1,2,4,3,5)
//     println(list.map{it * it})
// }

// Map-Based Questions (19–26) 
// 19. Create a mapOf student names and their marks, and print all key-value pairs using 
// forEach. 

// fun main(){
//     val stuDetails = mapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     for((key, value) in stuDetails){
//         println("$key -> $value")
//     }
// }

// 20. Use get(key) to retrieve and print a value from a map. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     println(stuDetails.get("Science"))
// }

// 21. Create a mutableMapOf, add a new entry using put(), and print the map. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     stuDetails.put("Hindi", 90)
//     for((key, value) in stuDetails){
//         println("$key -> $value")
//     }
// }

// 22. Remove a key from a map using remove() and display the updated map. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     stuDetails.remove("SST")
//     for((key, value) in stuDetails){
//         println("$key -> $value")
//     }
// }

// 23. Print all keys and all values separately using keys and values. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     println("Keys: ${stuDetails.keys}")
//     println("Values: ${stuDetails.values}")
// }

// 24. Check whether a given key exists using containsKey. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     println(stuDetails.containsKey("SST"))
// }

// 25. Check whether a value exists using containsValue. 

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     println(stuDetails.containsValue(89))
// }

// 26. Print the size of the map and check if it is empty using size and isEmpty().

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     println("Size: ${stuDetails.size}")
//     println("Is the map empty? ${stuDetails.isEmpty()}")
// }

// Array and SubList Questions (27–30) 
// 27. Create an array of 5 integers and print all elements using for loop and indices. 

// fun main(){
//     val arr = arrayOf(1,2,3,4,5)
//     for(i in arr.indices){
//         println("$i -> ${arr[i]}")
//     }
// }

// 28. Find the largest number in an array using a loop. 

// fun main(){
//     val arr = arrayOf(2,4,6,2,9)
//     var largest = arr[0]
//     for(i in arr.indices-1){
//         if(arr[i] > largest)
//         largest = arr[i]
//     }
//     println(largest)
// }

// 29. From a List of 10 numbers, create a subList from index 3 to 7 and print it. 

// fun main(){
//     val list = listOf(1,2,3,4,5,6,7,8,9,10)
//     val subList = list.subList(2,7)
//     println(subList)
// }

// 30. Create a List of 10 values, and use withIndex() to print index-value pairs. 

// fun main(){
//     val list = listOf(1,2,3,4,5,6,7,8,9,10)
//     for(i in list.withIndex()){
//         println(i)
//     }
// }

// Exception 
// 1. Write a function getCharacterAtIndex(str: String, index: Int) that returns the character at 
// the given index. If the index is out of bounds, catch the exception and return '?'. 

// fun getCharacterAtIndex(str: String, index: Int): Char{
//     try{
//         return str[index]
//     }catch(e: IndexOutOfBoundsException){
//         println(e.message)
//         return '?'
//     }
// }
// fun main(){
//     println(getCharacterAtIndex("Hello", 5))
// }

// 2. Create a function parseDouble(value: String): Double which converts a string to a 
// Double. If the input is invalid, throw NumberFormatException with message "Invalid 
// double input". 

// fun parseDouble(value: String): Double{
//     try{
//         return value.toDouble()
//     }catch(e: NumberFormatException){
//         println("Invalid double input")
//         return 0.0
//     }
// }

// fun main(){
//     println(parseDouble("hello"))
// }

// 3. Write a program to divide two numbers entered by the user. Handle division by zero 
// using a try-catch block, and always print "End of operation" using finally. 

// fun main(){
// //     val num = readLine()
// //     val deno = readLine()
//     val deno = 0
//     val num = 5
//     try{
//         val result = num/deno
//         println(result)
//     }catch(e: ArithmeticException){
//         println(e.message)
//     }finally{
//         println("End of operation")
//     }
// }

// 4. Write a function validateEmail(email: String) that throws IllegalArgumentException if 
// email does not contain @ and . characters. 

// fun validateEmail(email: String){
//     if(!(email.contains("@") && email.contains("."))){
//         throw IllegalArgumentException("Not valid")
//     }else{
//         println("Valid email")
//     }
// }
// fun main(){
//     try{
//         validateEmail("abcgmailcom")
//     }catch(e: IllegalArgumentException){
//         println(e.message)
//     }
// }

// 5. Create a PasswordTooShortException class and use it in a function 
// checkPassword(password: String) which throws this custom exception if the password is 
// less than 6 characters. 

// class PasswordTooShortException(message: String): Exception(message)

// fun checkPassword(password: String){
//     if(password.length < 6){
//         throw PasswordTooShortException("Password is too short")
//     }else{
//         println("Correct")
//     }
// }

// fun main(){
//     try{
//         checkPassword("12234")
//     }catch(e: PasswordTooShortException){
//         println(e.message)
//     }
// }

// 6. Create a function getUserAge(input: String) that parses the age from the string. If parsing 
// fails, catch the exception and return -1 as default. 

// fun getUserAge(input: String): Int{
//     try{
//         return input.toInt()
//     }catch(e: NumberFormatException){
//         println("Invalid integer input")
//         return -1
//     }
// }

// fun main(){
//     println(getUserAge("hello"))
// }

// 7. Write a Kotlin program where you attempt to access the 5th element in a list. If it doesn’t 
// exist, log the error message, then rethrow the exception. 

// fun main(){
//     val list = listOf(1,2,3,4)
//     try{
//        	val result = list[5]
//         println(result)
//     }catch(e: IndexOutOfBoundsException){
//         println(e.message)
//         throw e
//     }
// }

// 8. Create a function validatePin(pin: String) that throws an exception if the PIN is not 
// exactly 4 digits and all numeric. Use a when block and throw inside it. 

// fun validatePin(pin: String){
//     when{
//         pin.length < 4 -> throw IllegalArgumentException("Pin is less than 4 digits")
//         pin.length > 4 -> throw IllegalArgumentException("Pin is greater than 4 digits")
//         pin.all{!it.isDigit()} -> throw IllegalArgumentException("Not numeric")
//         else -> println("Correct")
//     }
// }
// fun main(){
//     try{
//         validatePin("123dh")
//     }catch(e: IllegalArgumentException){
//         println(e.message)
//     }
// }

// 9. Write a function checkEligibility(name: String?, age: Int?) that: 
// o throws exception if name is null or blank 
// o throws exception if age is null or less than 18 
// o If valid, print "Eligible" 

// fun checkEligibility(name: String?, age: Int?){
//     if(name.isNullOrBlank()){
//         throw IllegalArgumentException("Name is null")
//     }else if(age == null){
//         throw IllegalArgumentException("Age is null")
//     }else if(age < 18){
//         throw IllegalArgumentException("Age is less than 18")
//     }else{
//         println("Eligible")
//     }
// }

// fun main(){
//     try{
//         checkEligibility(" ", 20)
//     }catch(e: IllegalArgumentException){
//         println(e.message)
//     }
// }

// 10. Create a program that simulates a banking system. If withdrawal amount is more than 
// balance, throw InsufficientBalanceException. 

// class InsufficientBalanceException(message: String): Exception(message)
// fun checkBalance(withdrawal: Double){
//     val balance = 10000.0
//     if(balance < withdrawal){
//         throw InsufficientBalanceException("Insufficient balance")
//     }else{
//         println("Withdrawal successfull")
//     }
// }
// fun main(){
//     try{
//         checkBalance(40000.0)
//     }catch(e: InsufficientBalanceException){
//         println(e.message)
//     }
// }

// 11. In a list of names, find the first name that starts with a capital letter. If not found, throw a 
// custom exception NoCapitalizedNameException. 

// class NoCapitalizedNameException(message: String): Exception(message)
// fun findCapital(list: List<String>){
//     for(i in list){
//         if(i[0].isUpperCase()){
//             println("Capital Name")
//         }else{
//             throw NoCapitalizedNameException("NoCapitalizedNameException")
//         }
//     }
// }
// fun main(){
//     try{
//         findCapital(listOf("Apple", "Banana", "orange"))
//     }catch(e: NoCapitalizedNameException){
//         println(e.message)
//     }
// }

// 12. Write a program that asks for two numbers and an operator (+, -, *, /). If an invalid 
// operator is given, throw IllegalArgumentException. 

// fun operate(a: Int, b: Int, op: String){
//     when(op){
//         "+" -> println(a+b)
//         "-" -> println(a-b)
//         "*" -> println(a*b)
//         "/" -> println(a/b)
//         else -> throw IllegalArgumentException("Enter correct operator")
//     }
// }
// fun main(){
//     try{
//         operate(2,3,"%")
//     }catch(e: IllegalArgumentException){
//         println(e.message)
//     }
// }

// 13. Write a nested try-catch block to read a number from the user, divide it by another 
// number, and convert result to string. Handle each possible failure appropriately. 

// fun main(){
//     try{
//         val result = 10/0
//         try{
//             val resultString = result.toString()
//             println(resultString)
//         }
//         catch(e: NumberFormatException){
//             println(e.message)
//         }
//     }catch(e: ArithmeticException){
//         println(e.message)
//     }
// }

// 14. Create a function checkListItems(list: List<String>) that throws IllegalStateException if 
// the list contains any blank string. 

// fun checkListItems(list: List<String>){
//     for(i in list){
//         if(i.isBlank()){
//             throw IllegalStateException("List is blank")
//         }else{
//             println("Correct")
//         }
//     }
// }
// fun main(){
//     try{
//         checkListItems(listOf(""))
//     }catch(e: IllegalStateException){
//         println(e.message)
//     }
// }

// 15. Write a function getFileContent(filePath: String) which: 
// • throws FileNotFoundException if file doesn’t exist 
// • always prints "File read attempted" in finally

// import java.io.File
// import java.io.FileNotFoundException

// fun getFileContent(filePath: String){
//     val file = File(filePath)
//     if (!file.exists()) {
//         throw FileNotFoundException("File not found at path: $filePath")
//     }else{
//         println("File exists")
//     }
// }

// fun main() {
//     try {
//         getFileContent("example.txt")
//     } catch (e: FileNotFoundException) {
//         println("Caught Exception: ${e.message}")
//     }
// }