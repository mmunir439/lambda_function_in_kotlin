//a function that has no name and type is inferred
//lambda function has two ways
//1)
val x={x: Int,y: Int->x+y}// one way
//2)
val m:(Int,Int)->Int={x,y->x+y}
//main function
fun main(){
   println( x(2,2))
    println(m(3,2))
}