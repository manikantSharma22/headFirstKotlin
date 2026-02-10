fun main(args: Array<String>) {
    println("Manikant");
    var x: Byte = 127;
    println(x);
    var y: Short = (x + 10).toShort();
    println(y);

    var a: Long = 5;
    var b: Long = a;
    b = 6;
    println("a $a");
    println("b $b");

    var p = 83.34F;
    println("p $p")

}