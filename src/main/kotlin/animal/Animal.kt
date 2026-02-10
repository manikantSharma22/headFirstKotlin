package animal

open class Animal {
    open val image: String = ""
    open val food: String = ""
    open val habitat: String = ""
    val hunger: Int = 10

    open fun makeNoise() {
        println("The Animal is making noise")
    }

    open fun eat(){
        println("The Animal is eating $food")
    }

    open fun roam(){
        println("The Animal is roaming in $habitat")
    }

    fun sleep(){
        println("The Animal is sleeping!")
    }
}

open class Canine: Animal() {
    override fun roam() {
        println("The Canine is roaming")
    }
}