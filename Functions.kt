//higher order function
fun operate(a: Int, b: Int, op:(Int,Int) -> Int): Int{
    return op(a,b)
}

//vararg
fun m1(vararg msg : String){
    for(msgs in msg)
    println(msgs)
}

//funtion with values
fun add(a: Int = 5, b: Int = 10) : Int{
    return a+b
}

fun main() {
    //higher order funtion
    val result = operate(1,2){p,q -> p+q}
    println(result)
    
    //scope function
    val name: String ?= "Hello"
    name?.let{
        println("Length: ${name.length}")
    }
    
    //vararg
    m1("Hello")
    m1("hello", "how", "are", "you")
    val names = arrayOf("A", "B", "C")
    m1(*names)
    
    //anonymous function
    val greet = {name : String -> "Hello $name"}
    println(greet("Mohan"))
    
    val add = fun(a: Int, b: Int): Int{
        return a+b
    }
    println(add(5,6))
    
    //function with values
    println(add(a = 10))
}