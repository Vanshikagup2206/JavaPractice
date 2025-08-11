// fun main(){
//     val names = arrayOf("Apple", "Banana")
// //     names.add("Mango")
// for(i in names.indices)
//     println("${i+1} ${names[i]}")
// }

// fun main(){
//     val names = mutableSetOf("Apple", "Banana")
//      names.add(10)
//      println(names)
// }

// fun main(){
//     val countryCode = mapOf("IN" to "India", "US" to "United States", "JP" to "Japan")
//     println("${countryCode["IN"]}")
//     for((key,value) in countryCode){
//         println("$key -> $value")
//     }
// }

// fun main(){
//     val countryCode = mutableMapOf("IN" to "India", "US" to "United States", "JP" to "Japan")
//     println("${countryCode["IN"]}")
//     countryCode["UP"] = "Uttar Pradesh"
//     for((key,value) in countryCode){
//         println("$key -> $value")
//     }
// }

// data class Student(
//     val name: String,
//     val marks: Int
// )
// fun main(){
//     val std : List<Student> = listOf(
//         Student("Name1", 26),
//         Student("Name2", 46),
//         Student("Name3", 86)
//     )
//     println(std)
//     for(i in std){
//         println(i)
//     }
// }

// 1. Write a Kotlin program to create an array of 5 integers and print the sum of all elements.

// fun main(){
//     val arr = arrayOf(1,2,3,4,5)
//     var sum = 0
//     for(i in arr){
//         sum += i
//     }
//     println(sum)
// }

// 2. Create an array of strings representing 5 subject names. Print them using a for loop.

// fun main(){
//     val arr = arrayOf("English", "Hindi", "Maths", "Science", "SST")
//     for(i in arr)
//     println(i)
// }

// 3. Initialize an array of 10 numbers. Replace every even number with zero and print the array.

// fun main(){
//     val arr = arrayOf(1,2,3,4,5,6,7,8,9,10)
//     for(i in arr.indices){
//         if(arr[i] % 2 == 0)
//         arr[i] = 0
//     }
//     for(i in arr){
//         println(i)
//     }
// }

// 4. Write a function that takes an array of integers and returns the maximum value.

// fun returnMax(arr: Array<Int>): Int{
//     val max = arr.max()
//     return max
// }
// fun main(){
//     val arr = arrayOf(1,2,3,4,5)
//     println(returnMax(arr))
// }

// 5. Write a Kotlin program to find the average of values stored in an array of size 6.

// fun main(){
//     val arr = arrayOf(1,2,3,4,5,6)
//     var sum = 0
//     for(i in arr){
//         sum += i
//     }
//     println(sum/6)
// }

// 6. Create a List of 5 names. Print the name at index 2.

// fun main(){
//     val list = listOf("Rahul", "Abc", "Xyz", "Pqr", "Sakshi")
//     println(list[2])
// }

// 7. Create a mutableListOf of city names. Add 2 more cities and remove 1. Then print the final list.

// fun main(){
//     val list = mutableListOf("A", "B", "C", "D")
//     list.add("E")
//     list.add("F")
//     list.remove("F")
//     println(list)
// }

// 8. Write a program that uses listOf() to store marks and prints only those above 70 using filter.

// fun main(){
//     val list = listOf(20,80,75,30)
//     println(list.filter{ it > 70})
// }

// 9. Create a List of integers and use the map function to generate a new list containing their squares.

// fun main(){
//     val list = listOf(1,2,3,4)
//     println(list.map{it -> it * it})
// }

// 10. Write a Kotlin function that accepts a List<String> of fruits and prints the list in reverse order.

// fun reverseOrder(list: List<String>): List<String>{
//     return list.reversed()
// }
// fun main(){
//     val list: List<String> = listOf("Abc", "Xyz", "Pqr")
//     println(reverseOrder(list))
// }

// 11. Create a Set with duplicate values. Print it and explain how duplicates are handled.

// fun main(){
//     val arr = setOf("A", "B", "A", "C")
//     println(arr)//duplicates will be removed by default
// }

// 12. Create a mutableSetOf of roll numbers. Add a new roll number, then try adding a duplicate. Print the result.

// fun main(){
//     val roll = mutableSetOf(1,2,3,4)
//     roll.add(5)
//     println(roll)
//     roll.add(1)
//     println(roll)
// }

// 13. Write a function that checks if a given number exists in a Set and returns true or false.

// fun exists(num: Set<Int>, k: Int): Boolean{
//     var exists = false
//     for(i in num){
//         if(i == k)
//         exists = true
//     }
//     return exists
// }

// fun main(){
//     val num = setOf(1,2,3,4,5)
//     println(exists(num,1))
//     println(exists(num,8))
// }

// 14. Create a mapOf() to store employee names and their IDs. Print each name with its corresponding ID.

// fun main(){
//     val empDetails = mapOf(101 to "Abc", 102 to "Xyz", 103 to "Pqr")
//     for((key, value) in empDetails){
//         println("$key -> $value")
//     }
// }

// 15. Create a mutableMapOf to store subjects and marks. Update marks of one subject and remove another. Print the final map.

// fun main(){
//     val stuDetails = mutableMapOf("Maths" to 89, "Science" to 90, "SST" to 80)
//     stuDetails["Hindi"] = 90
//     stuDetails.remove("SST")
//     for((key, value) in stuDetails){
//         println("$key -> $value")
//     }
// }