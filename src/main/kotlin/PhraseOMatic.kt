
fun main(array: Array<String>){
    println("Start");
    val randomNumber = (Math.random()*10).toInt();
    println(randomNumber);

    val array = arrayOf(1,2,3);
    println("array first: ${array[0]}")
    println("array second: ${array[1]}")


//    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException
//    val hobbits = arrayOf("Hi", "How" , "are" , "you");
//    var x = 0;
//    while(x<5){
//        println("$x: ${hobbits[x]}");
//        x ++;
//    }

    // This code will run , it will print the reference of the arr2 each time the loop runs
    val arr2 = arrayOf("Where", "are" , "you");
    var x = 0;
    while(x<3){
        println("$x: $arr2[x]");
        x ++;
    }


}