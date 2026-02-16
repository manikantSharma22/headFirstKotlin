package recipes

data class Recipe(val title: String , val isVegetarian: Boolean = false, val mainIngredient: String = "Salt" , val difficulty: String = "Easy")

class Mushroom(val size: Int , val isMagic: Boolean){
    constructor(isMagic: Boolean): this(0,isMagic) {
        // Do anything
        println("Secondary Constructor called")
    }
}

fun findRecipes(title: String = "" , ingredient: String = "" , isVegetarian: Boolean = false , difficulty: String = ""): Array<Recipe> {
    return arrayOf(Recipe(title,isVegetarian,ingredient,difficulty))
}

fun addNumbers(a: Int ,b: Int): Int {
    return a + b
}

fun addNumbers(a: Double , b: Double): Double {
    return a + b
}

fun main(args: Array<String>) {
    val r1 = Recipe("Thai Curry" , false)
    val r2 = Recipe("Thai Curry" , false)
    val r3 = r1.copy(title = "Chicken Bhuna")
    println("r1 hash code: ${r1.hashCode()}")
    println("r2 hash code: ${r2.hashCode()}")
    println("r3 hash code: ${r3.hashCode()}")
    println("r1 toString: $r1")
    println("r1 == r2 ? ${r1 == r2}")
    println("r1 === r2 ? ${r1 === r2}")
    println("r1 == r3 ? ${r1 === r3}")
    val (title,vegetarian , mainIngredient , difficulty) = r1
    println("title is $title and vegetarian is $vegetarian with main ingredient as $mainIngredient and difficulty $difficulty")

    val m1 = Mushroom(6,false)
    println("m1 size is ${m1.size} and isMagic is ${m1.isMagic}")

    val m2 = Mushroom(true)
    println("m2 size is ${m2.size} and isMagic is ${m2.isMagic}")

    println(addNumbers(2,5))
    println(addNumbers(1.7,7.8))

    
}

