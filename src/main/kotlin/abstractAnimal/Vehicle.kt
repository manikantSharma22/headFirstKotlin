package abstractAnimal

class Vehicle : Roamable {
    override fun roam() {
        println("The Vehicle is roaming")
    }
}

interface A {
    fun myFunction(){
        println("From A")
    }
}

interface B {
    fun myFunction(){
        println("From B")
    }
}

class X: A , B{
    override fun myFunction() {
        super<A>.myFunction()
        super<B>.myFunction()
        println("From X class")
    }
}

fun main(args: Array<String>) {
    val x = X();
    x.myFunction()
}