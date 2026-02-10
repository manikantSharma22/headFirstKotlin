package animal

class Hippo: Animal() {
    override val image: String = "hippo.jpg";
    override var food: String = "grass"
        get() = field
        set(value){
            field = value
        }

    override val habitat: String = "water"

    override fun eat() {
        println("The Hippo is eating $food")
    }

    override fun makeNoise() {
        println("Grunt! Grunt!")
    }
}