package abstractAnimal

abstract class Animal2: Roamable {
    abstract val image: String
    abstract val food: String
    abstract val habitat: String

    abstract fun makeNoise()
    abstract fun eat()

    override fun roam() {
        println("The Animal is roaming")
    }

    fun sleep(){
        println("The Animal is sleeping!")
    }
}

abstract class Canine2: Animal2() {
    override fun roam() {
        println("The Canine2 is roaming")
    }
}

class Vet {
    fun giveShot(animal2: Animal2){
        animal2.makeNoise()
    }
}

class Hippo2: Animal2() {
    override val image: String = "hippo2.jpg";
    override val food: String = "grass"

    override val habitat: String = "water"


    override fun eat() {
        println("The Hippo is eating $food")
    }

    override fun makeNoise() {
        println("Grunt! Grunt!")
    }

    override fun roam() {
        println("The Hippo is roaming in $habitat")
    }
}

class Wolf2: Canine2() {
    override val image: String = "wolf2.jpg"
    override val food: String = "meat"
    override val habitat: String = "forests"
    override fun makeNoise() {
        println("Hooooowl2!")
    }

    override fun eat() {
        println("The Wolf2 is eating $food")
    }

}

fun main(args: Array<String>){
    val roamables = arrayOf(Hippo2(), Wolf2(), Vehicle())
    val vet = Vet();

    for (item in roamables){
        item.roam()
        if(item is Animal2 ){
            item.eat()
            vet.giveShot(item)
        }

    }

}