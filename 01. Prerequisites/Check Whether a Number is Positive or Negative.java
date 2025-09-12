class Main{
    public static void main(String[] args) {
      
    // Brute Force approach using if else or nested if else 

        // int number = 8;

        // if(number > 0){
        //     System.out.println("Positive");
        // }else if(number < 0){
        //     System.out.println("Negative");
        // }else{
        //     System.out.println("Zero");
        // }


    // Using Ternary Operator

        int number = 10;
        String result = number > 0 ? "Positive" : "Negative";

        if(number ==0){
            System.out.println("Zero");
        }else{
            System.out.println(result);
        }

    }
}