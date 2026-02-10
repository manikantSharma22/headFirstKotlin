package animal

class Vet {
    fun giveShot(animal: Animal){
        animal.makeNoise();
    }
}

fun main(args: Array<String>) {
    val animals = arrayOf(Hippo(), Wolf());
    for(item in animals){
        item.roam();
        item.eat()
    }

    val vet = Vet();
    vet.giveShot(animals[0])
    vet.giveShot(animals[1])
}