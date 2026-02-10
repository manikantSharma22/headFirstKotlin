package rockPaperScissors

fun main(args: Array<String>){
    println("Game Started");

    val options: Array<String> = arrayOf("Rock","Paper","Scissors");
    val computerChoice = getGameChoice(options);

    val userChoice = getUserChoice(options);

    printResult(computerChoice,userChoice);

}

fun getGameChoice(options: Array<String>): String {
    val optionsLength = options.size;
    val randomIndex = (Math.random()*optionsLength).toInt();
    return options[randomIndex];
}

fun getUserChoice(options: Array<String>): String{
    while(true){
        print("Please enter one of the following:");
        for(option in options){
            print(" $option");
        }
        println(".");
        val userInput = readlnOrNull();
        if(userInput !== null && userInput in options){
            return userInput;
        }
        println("You must enter a valid choice.")
    }
}

fun printResult(computerChoice: String , userChoice: String) {
    if(computerChoice == userChoice){
        println("Tie!");
        return;
    }
    var result = "";
    if((computerChoice == "Rock" && userChoice == "Scissors")
        || (computerChoice == "Scissors" && userChoice == "Paper")
        || (computerChoice == "Paper" && userChoice == "Rock")){
        result = "You Lost!"
    }
    else{
        result = "You Won!"
    }

    println( "You chose $userChoice, I chose $computerChoice. $result.");
}