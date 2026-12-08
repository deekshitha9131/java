public class PrintPrimes {
    public static void main(String[] args) {
        int start = 9;
        int end = 20;
        for (int num = start; num<end+1; num++){
            boolean isPrime = true;
            if (num<=1){
                isPrime = false;
            }
            else{
                for(int i = 2; i<=Math.sqrt(num); i++){
                    if(num%i == 0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime){
                System.out.println(num+" ");
            }
        }
    }
}
