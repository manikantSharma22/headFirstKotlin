package songs

class Song (val title: String , val artist: String) {
    lateinit var popularity: String ;
    val artistNameInUppercase: String
        get() = artist.uppercase();

    fun play() {
        println("Playing the song $title by $artist")
    }

    fun stop() {
        println("Stopped playing $title")
    }
}

class Duck {
    fun quack() {
        println("Quack Quack Quack!")
    }
}

fun main(args: Array<String>){
    val song1 = Song("Bulleya" , "Papon");
    val song2 = Song("Rahogi meri" , "Pritam")
    song1.play();
    song2.play();
    song1.stop();

    val duck1 = Duck();
    duck1.quack();
}