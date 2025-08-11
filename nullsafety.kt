// Declare a nullable String variable, assign it null, and print its value. What will be the output?

// fun main(){
//     var name: String ?= "Abc"
//     name = null
//     println(name)
// }

// Why does assigning null to a non-nullable variable throw a compilation error? Demonstrate with an example.

// fun main(){
//     var name: String = "Abc"
//     name = null //Null cannot be a value of a non-null type 'kotlin.String'.
//     println(name)
// }

// Write a function that accepts a nullable String and prints "Valid" if it's not null, otherwise "Invalid".

// fun check(str: String?){
//     if(str != null){
//         println("Valid")
//     }else{
//         println("Invalid")
//     }
// }
// fun main(){
//     check("")
//     check(null)
// }

// Create a nullable String and use the safe call operator to print its length.

// fun main(){
//     val name: String ?= "Abc"
//     val length = name?.length
//     println(length)
// }

// What is the output of calling a method (e.g., .toUpperCase()) on a null variable using the safe call operator?

// fun main(){
//     val name: String ?= "Abc"
//     val length = name?.uppercase()
//     println(length)
// }

// Rewrite the following code using a safe call:
// if (name != null) {
//     println(name.length)
// }

// fun main(){
//     val name: String ?= "Abc"
//     if(name != null){
//     	val length = name?.length
//         println(length)
//     }
// }

// Use the Elvis operator to assign a default value "Guest" to a nullable username.

// fun main(){
//     val username: String ?= null ?: "Guest"
//     println(username)
// }

// Convert a nullable Int to 0 if it's null using the Elvis operator.

// fun main(){
//     var num: Int ?= null ?: 0
//     println(num)
// }

// Write a function that returns the length of a nullable string, or returns -1 if it is null.

// fun returnLength(str: String?): Int{
//     if(str != null){
//         return str.length
//     }
//     else
//     return -1
// }
// fun main(){
//     println(returnLength("hello"))
//     println(returnLength(null))
// }

// Demonstrate a scenario where using !! causes a NullPointerException. What is the safest way to avoid this?

// fun main(){
//     var str: String? = null
//     println(str!!.length) 
// }

//instead use ?. safe call operator

// fun main(){
//     var str: String? = null
//     println(str?.length) 
// }

// Rewrite a function that uses !! with a safer alternative using ?. or ?:.

// fun main(){
//     var str: String? = null
//     println(str?.length) 
// }

// fun main(){
//     var str: String? = null 
//     var length = str?.length ?: -1
//     println(length) 
// }

// In which situations should !! be avoided? Write a code snippet where using it is risky.

//when we have null string avoid !!

// fun main(){
//     var str: String? = null
//     println(str!!.length) 
// }

// Write a function that checks if a variable is not null, then prints its length (demonstrating smart cast).

// fun calculateLength(str: String?){
//     if(str != null){
//         println("Length: ${str.length}")
//     }
//     else
//     	println("String is null")
// }

// fun main(){
//     calculateLength("hello")
//     calculateLength(null)
// }

// Why can Kotlin access .length without a cast inside an if (str != null) block?

// because we have already removed null condition through if block

// Write a function that takes a nullable Double? and prints the square if it's not null.

// fun calculateSquare(num: Double?){
//     if(num != null)
//     println("Square: ${num * num}")
//     else
//     println("Null value")
// }

// fun main(){
//     calculateSquare(5.0)
//     calculateSquare(null)
// }

// Rewrite the following code using let to avoid manual null check:
// if (userName != null) {
//     println(userName.toUpperCase())
// }

// fun main(){
//     val userName: String ?= null
//     userName?.let{
//         println(it.uppercase())
//     }
// }

// How does let help in executing code only when the object is not null? Give an example.

// fun main(){
//     val userName: String ?= null
//     userName?.let{
//         println(it.uppercase())
//     }
// }

// Combine ?.let and Elvis operator in a single line to print a message or a default one if null.

// fun main(){
//     val name: String ?= "null"
//     name?.let{ println("Hello $it") } ?: println("Hello Guest")
// }

// Create an object of type Any, try to cast it to String using as?, and print the result.

// fun main(){
//     val name: Any ?= "hello"
//     val str: String ?= name as? String
//     println(str)
// }

// What will happen if you try to cast an Int to String using as?? Show the output using a practical example.

// it will print null

// fun main(){
//     val num: Any ?= 10
//     val str: String ?= num as? String
//     println(str) 
// }