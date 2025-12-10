package com.mrgogu.coffeemachine


//fun main(){
//    makeCoffee(1,"Devid")
//    makeCoffee(33, "Andie")
//    makeCoffee(-2, "Sara")
//    makeCoffee(0, "John")
//}
//fun makeCoffee(sugercubes : Int,name : String){
//   if (sugercubes ==1 ){
//       println("add 1 cube into the $name's coffee")
//   }
//    else if (sugercubes < 0){
//        println("invalid input")
//   }
//    else if (sugercubes==0){
//        println("No sugercubes in $name's coffee")
//   }
//    else{
//       println("add $sugercubes cubes into the $name's coffee")
//   }


//fun main(){
//    println("How many Number of sugar cubes?")
//    val sugarcubes = readln().toInt()
//    println("Enter your name:")
//    val name=readln()
//    makeCoffee(sugarcubes,name)
//
//}
//fun makeCoffee(sugarcubes : Int,name : String){
//    if (sugarcubes ==1 ){
//        println("add 1 cube into the $name's coffee")
//    }
//    else if (sugarcubes < 0){
//        println("invalid input")
//    }
//    else if (sugarcubes==0){
//        println("No sugarcubes in $name's coffee")
//    }
//    else{
//        println("add $sugarcubes cubes into the $name's coffee")
//    }
//}

data class Coffeemachine(val sugarcubes: Int,val name: String,val size: String,val creamamount:Int)

fun main(){
    println("Enter Cup Size: L = Large or M = Medium or S = Small ")
    println("Enter your name:")
    val name=readln()
    println("How many Number of sugar cubes?")
    val sugarcubes=readln().toInt()
    println("Tell me the size of cup")
    val size =readln()
    println("tell the amount of cream in ml")
    val creamamount=readln().toInt()

      var coffeeforgovind= Coffeemachine(sugarcubes,name,size,creamamount)
//    var coffeeforgovind= Coffeemachine(2,"Govind","Medium",2) already provided input values
    makeCoffee(coffeeforgovind)
}
fun makeCoffee(coffeemachine: Coffeemachine){
    if (coffeemachine.sugarcubes ==1 ){
        println("Add 1 cube into the ${coffeemachine.name}'s coffee with ${coffeemachine.size} size and add ${coffeemachine.creamamount}ml cream")
    }
    else if (coffeemachine.sugarcubes < 0){
        println("invalid input")
    }
    else if (coffeemachine.sugarcubes==0){
        println("No sugar cubes in ${coffeemachine.name}'s coffee with ${coffeemachine.size} size and add ${coffeemachine.creamamount}ml cream")
    }
    else{
        println("Add ${coffeemachine.sugarcubes} cubes into the ${coffeemachine.name}'s coffee with ${coffeemachine.size} size and add ${coffeemachine.creamamount}ml cream")
    }
}