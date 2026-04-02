//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner scanner = new Scanner(System.in);

//    1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//    two numbers , takes two numbers as input
    System.out.println("------------- Q1 ------------------");
    System.out.println("Input first number: ");
    int input1 = scanner.nextInt();
    System.out.println("Input second number: ");
    int input2 = scanner.nextInt();

    System.out.println(input1 + "+" + input2 + " = " + (input1 + input2) + "\n" +
            input1 + " - " + input2 + " = " + (input1 - input2) + "\n" +
            input1 + " x " + input2 + " = " + (input1 * input2) + "\n" +
            input1 + " / " + input2 + " = " + (input1 / input2) + "\n" +
            input1 + " mod " + input2 + " = " + (input1 % input2) + "\n");


    //
//    2. Write a Java program that takes a number as input and prints its multiplication table up to
//    10.
    System.out.println("------------- Q2 ------------------");

    System.out.println("Input a number: ");
    int num = scanner.nextInt();
    for (int i = 1; i <= 10; i++) {
        System.out.println(num + " x " + i + " = " + (num * i));
    }

    // 3.Write a Java program to print the area and perimeter of a circle.
    System.out.println("------------- Q3 ------------------");

    System.out.println("Input a Radius= ");
    Double radius = scanner.nextDouble();
    double area = Math.PI * radius * radius;
    double perimeter = 2 * Math.PI * radius;
    System.out.println("Perimeter is = " + perimeter + "\n" +
            "Area is = " + area);

    // 4. Java program to find out the average of a set of integers
    System.out.println("------------- Q4 ------------------");
    System.out.println("Enter the count of numbers: ");
    int countOfNumbers = scanner.nextInt();
    double average = 0;
    for (int i = 1; i <= countOfNumbers; i++) {
        System.out.println("Enter an integer: ");
        int integer = scanner.nextInt();
        average = average + integer;
    }
    System.out.println("The average is: " + (average / countOfNumbers));


// 5. Write a Java program that accepts three integers as input, adds the first two integers
//together, and then determines whether the sum is equal to the third integer.
    System.out.println("------------- Q5 ------------------");
    System.out.println("Input the first number : ");
    int firstNumber = scanner.nextInt();
    System.out.println("Input the second number : ");
    int secondNumber = scanner.nextInt();
    System.out.println("Input the third number : ");
    int thirdNumber = scanner.nextInt();
    scanner.nextLine();
    int sumOfFirstAndSecondNumber = firstNumber + secondNumber;
    boolean isEqual = false;
    if (sumOfFirstAndSecondNumber == thirdNumber) {
        isEqual = true;
    }

    System.out.println("The result is: " + isEqual);


    // 6. Write a Java program to reverse a word.
    System.out.println("------------- Q6 ------------------");
    System.out.println("Input a word: ");
    String inputWord = scanner.nextLine();
    String reverserString = "";
    for (int i = inputWord.length() - 1; i >= 0; i--) {

        reverserString = reverserString + inputWord.charAt(i);

    }
    System.out.println("Reverse word: " + reverserString);

// 7 - Java program to check whether the given number is even or odd
    System.out.println("------------- Q7 ------------------");
    System.out.println("Enter a number: ");
    int number = scanner.nextInt();
    if (number % 2 != 0) {
        System.out.println("The number is Odd");
    } else if (number % 2 == 0) {
        System.out.println("The number is Even");
    }

// 8 - Java program to convert the temperature in Centigrade to Fahrenheit
    System.out.println("------------- Q8 ------------------");

    System.out.println("Enter temperature in Centigrade: ");
    double centigrade = scanner.nextInt();
    scanner.nextLine();

    System.out.println("Temperature in Fahrenheit is: " + ((centigrade * 1.8) + 32));


    // 9.Write a Java program that takes a string and a number from the user,then prints the
    //character in the given index.
    System.out.println("------------- Q9 ------------------");
    System.out.println("Input a string: ");
    String inputString = scanner.nextLine();
    System.out.println("Input a number: ");
    int inputNumber = scanner.nextInt();
    scanner.nextLine();

    System.out.println(inputString.charAt(inputNumber));

    //10. Write a Java program to print the area and perimeter of a rectangle.

    System.out.println("------------- Q10 ------------------");
    System.out.println("Width: ");
    double width = scanner.nextDouble();
    System.out.println("Height: ");
    double height = scanner.nextDouble();

    System.out.println(
            "Area is " + width + " * " + height + " = " + (height * width)
                    + "\n" + "Perimeter is " + "2 * (" + width + " + " + height + ") = "
                    + (2 * (height + width)));

    //11. Write a Java program to compare two numbers.
    System.out.println("------------- Q11 ------------------");
    System.out.println("Input first integer: ");
    int firstInteger = scanner.nextInt();
    System.out.println("Input second integer: ");
    int secondInteger = scanner.nextInt();
    if (firstInteger == secondInteger) {
        System.out.println(firstInteger + " == " + secondInteger);
    } else if (firstInteger != secondInteger) {
        System.out.println(firstInteger + " != " + secondInteger);
        if (firstInteger > secondInteger) {
            System.out.println(firstInteger + " > " + secondInteger);
            if (firstInteger >= secondInteger) {
                System.out.println(firstInteger + " >= " + secondInteger);
            }
        } else if (firstInteger < secondInteger) {
            System.out.println(firstInteger + " < " + secondInteger);
            if (firstInteger <= secondInteger) {
                System.out.println(firstInteger + " <= " + secondInteger);
            }
        }
    }

    // 12. Write a Java program to convert seconds to hours, minutes and seconds.
    System.out.println("------------- Q12 ------------------");
    System.out.println("Input seconds: ");
    int secondsInput = scanner.nextInt();
    int hours = secondsInput / 3600;
    int minutes = (secondsInput % 3600) / 60;
    int seconds = secondsInput % 60;
    System.out.println(hours + ":" + minutes + ":" + seconds);


    //13. Write a Java program that accepts four integers from the user and prints equal if all
    //four are equal, and not equal otherwise.
    System.out.println("------------- Q13 ------------------");

    System.out.println("Input first number: ");
    int firstNum = scanner.nextInt();
    System.out.println("Input second number: ");
    int secondNum = scanner.nextInt();
    System.out.println("Input third number: ");
    int thirdNum = scanner.nextInt();
    System.out.println("Input fourth number: ");
    int fourthNum = scanner.nextInt();
    if (firstNum == secondNum && secondNum == thirdNum && thirdNum == fourthNum) {
        System.out.println("Numbers are  equal!");

    } else {
        System.out.println("Numbers are not equal!");
    }


    // 14. Write a Java program that reads an integer and check whether it is negative, zero, or
    //positive.
    System.out.println("------------- Q14 ------------------");
    System.out.println("Input a number: ");
    int numberInput = scanner.nextInt();
    if (numberInput > 0) {
        System.out.println("Number is positive");
    } else if (numberInput < 0) {
        System.out.println("Number is negative");
    } else {
        System.out.println("Number is ZERO");
    }


    // 15.Write a program to enter the numbers till the user wants and at the end it
    //should display the count of positive, negative and zeros entered (End loop use -1 ,
    //Don’t count -1).
    System.out.println("------------- Q15 ------------------");
    System.out.println("enter the numbers ");
    int countOfPositivesNumber = 0;
    int countOfZeroNumber = 0;
    int countOfNegativesNumber = 0;
    for (int i = 0; i > -1; i++) {
        int inputNum = scanner.nextInt();
        if (inputNum == -1) {
            break;
        }
        if (inputNum > 0) {
            countOfPositivesNumber += 1;
        } else if (inputNum < 0) {
            countOfNegativesNumber += 1;

        } else {
            countOfZeroNumber += 1;
        }
    }
    System.out.println(countOfPositivesNumber + " positives\n" +
            countOfZeroNumber + " zero\n" +
            countOfNegativesNumber + " negatives");


    // 16 - Write a program that prompts the user to input an integer and then outputs the
    //number with the digits reversed.
    System.out.println("------------- Q16 ------------------");

    System.out.println("Input a number: ");
    int numInput = scanner.nextInt();
    String reversed = "";
    // i use String type so I can keep the zero number
    while (numInput != 0) {
        int digit = numInput % 10;
        // last num
        reversed = reversed + digit;
        numInput /= 10;
        // to delete last num

    }
    System.out.println(reversed);


    //17 - Write a program to enter the numbers till the user wants and at the end the
    //program should display the largest and smallest numbers entered.
    System.out.println("------------- Q17 ------------------");
    int largeNumber = 0;
    int smallNumber = 0;
    for (int i = 0; i >= 0; i++) {
        System.out.println("Enter number: ");
        int numinput = scanner.nextInt();
        scanner.nextLine();

        if (numinput > largeNumber) {
            largeNumber = numinput;
        } else if (numinput < smallNumber) {
            smallNumber = numinput;
        }
        System.out.println("Enter Q to quit the program or C to continue ");
        String userInput = scanner.nextLine();
        if (userInput.equalsIgnoreCase("q")) {
            break;
        } else if (userInput.equalsIgnoreCase("c")) {
            continue;
        }
    }
    System.out.println("the large number : " + largeNumber + "\n" +
            "the small number : " + smallNumber);

    // 18 - Determine and print the number of times the character ‘a’ appears in the input
    //entered by the user.
    System.out.println("------------- Q18 ------------------");
    System.out.println("Enter String: ");
    String stringInput = scanner.nextLine();
    int countOfA = 0;
    for (int i = 0; i <= stringInput.length() - 1; i++) {
        if (stringInput.charAt(i) == 'a') {
            countOfA += 1;
        }
    }
    System.out.println("Number of a's: " + countOfA);

}

