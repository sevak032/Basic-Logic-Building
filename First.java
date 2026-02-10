import java.util.Scanner;

public class First {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  any Number : ");
        int num = sc.nextInt();

        // int square = num * num;
        // System.out.println("Square of " + num + " is  " + square);



        // if(num % 3 == 0){
        //     System.out.println(num + " is divisible by 3");
        // }
        // else{
        //     System.out.println(num + " is not divisible by 3");
        // }



        // num = num % 10;
        // System.out.println(num + " is the last digit of the given number");



        // int reverse = 0;
        // while (num > 0) {
        //     int digit = num % 10;
        //     reverse = reverse * 10 + digit;
        //     num = num / 10;
        // }
        // reverse %= 10;
        // System.out.println(reverse + " is the first digit of the given number");



        // int product = 1;
        // while(num>0){
        //     int digit = num % 10;
        //     product *= digit;
        //     num /= 10;
        // }
        // System.out.println(product + " is the product of the digit of the given number");



        // int sum = 0;
        // while(num > 0){
        //     int digit = num % 10;
        //     sum += digit;
        //     num /= 10;
        // }
        // System.out.println(sum + " is the sum of the digit of the given number");



        // int evenCount = 0 ;
        // int  oddCount = 0;
        // while(num >0){
        //     int digit = num % 10;
        //     if(digit % 2 == 0){
        //         evenCount++;
        //     }
        //     else{
        //         oddCount++;
        //     }
        //     num /= 10;
        // }
        // System.out.println(evenCount + " is the count of even digit of the given number");
        // System.out.println(oddCount + " is the count of odd digit of the given number");




        
        // int digitCount = 0;
        // int originalNum = num;

        // while(num > 0){
        //     num /= 10;
        //     digitCount++;
        // }

        // System.out.println(digitCount + " is the number of digits in the given number");

        // int power = 1;
        // for(int i = 1; i <= digitCount - 1; i++){
        //     power *= 10;
        // }

        // int firstDigit = originalNum / (power / 10);
        // System.out.println(firstDigit + " is the first digit of the given number");




    // int temp = num;
    // int count = 0;
    // while(temp > 0){
    //     count ++;
    //     temp /= 10;
    // }

    // if(count % 2 != 0){
    //     int midDigt = count/2;
    // temp = num ;
    // while(midDigt > 0){
    //     temp /= 10;
    //     midDigt -- ;
    // }
    // System.out.println(temp % 10 );
    // }

    // else{
    //     System.out.println("the given the number does not have middle digit");
    // }





    // int min = 9;
    // while(num >0){
    //     int digit = num % 10;
    //     if ( digit < min){
    //         min = digit;
    //     }
    //     num /= 10;
    // }
    // System.out.println(min + " is the smallest digit of the given number");

        

    // int max = 0;
    // while(num > 0){
    //     int digit = num % 10;
    //     if(digit > max){
    //         max = digit;
    //     }
    //     num /= 10;
    // }
    // System.out.println(max + " is the Largest digit of the given number");



    // for (int i = 0; i <= 9; i++) {
    //   int temp = num;
    //     while (temp > 0) {
    //         if (temp % 10 == i)
    //             System.out.print(i + " ");
    //         temp /= 10;
    //     }
    // }



        // for (int i = 9; i >= 0; i--) {
        // int temp = num;
        //     while (temp > 0) {
        //         if (temp % 10 == i)
        //             System.out.print(i + " ");
        //         temp /= 10;
        //     }
        // } 




        // int last = num % 10;
        // int first = num;
        // while(first >= 10){
        //     first /= 10;
        // }
        // System.out.println(first - last + " is the difference between the first and last digit of the given number");




        int count = 0;
        while(num > 0){
           if (num % 10 == 0){
            count++;
           }
           num /= 10;
        }
        System.out.println(count + " is the count of zero digit in the given number");


    }
    
}
