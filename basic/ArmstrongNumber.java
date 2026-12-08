public class ArmstrongNumber{
    public static void main(String[] args){
        int num = 153;
        int original = num;
        int armstrong = 0;
        int digits = String.valueOf(num).length();
        while (num>0){
            int digit = num % 10;
            armstrong += (int) Math.pow(digit, digits);
            num = num /10;
        }
        if (original == armstrong){
            System.out.println("The number is a armstrong number");
        }
        else{
            System.out.println("The number is not a armstrong number");
        }
    }
}