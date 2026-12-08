package Arrays;
public class SecondSmallest {
    public static void main(String[] args){
        int[] arr = {12,45,32,17,90};
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int num:arr){
            if(num<smallest){
                second = smallest;
                smallest = num; 
            }
            else if(num < second && num != smallest){
                second = num;
            }
        }
        System.out.println(second);
    }
}
