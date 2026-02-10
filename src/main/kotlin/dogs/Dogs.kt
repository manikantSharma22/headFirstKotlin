package dogs

class Dog(val name: String , weight_param: Int ,  breed_param: String){
    init {
        println("Dog $name has been created")
    }

    var activities = arrayOf("Walks");
    val breed = breed_param.uppercase();

    init {
        println("The breed is $breed")
    }

    var weight = weight_param
        get() = field
        set(value) {
            if (value > 0) field = value
        }

    val weightInKgs: Double
        get() = weight/2.2

    fun bark() {
        println(if (weight < 20) "Yip!" else "Woof!")
    }
}


fun main(args: Array<String>) {
    val myDog = Dog("Entertainment", 70 , "Labrodor")
    myDog.bark()
    myDog.weight = 10;
    println("Weight in kgs is ${myDog.weightInKgs}")
    println(myDog.weight);
    myDog.bark();
}