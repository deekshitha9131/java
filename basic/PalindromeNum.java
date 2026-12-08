public class PalindromeNum{
    public static void main(String[] args){
        int num = 12321;
        int original = num;
        int rev = 0;
        while(num > 0){
            int digit = num%10;
            rev = rev*10+digit;
            num = num/10;
        }
        if (original == rev){
            System.out.println("The number is a palindrome");
        }
        else{
            System.out.println("The number is not a palindrome");
        }
    }
}