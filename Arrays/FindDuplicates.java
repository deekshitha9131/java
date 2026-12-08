package Arrays;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {10,20,30,10,20,50};
        for (int i = 0; i<arr.length;i++){
            boolean printed = false;
            for(int k = 0; k<i; k++){
                if (arr[k] == arr[i]){
                    printed = true;
                    break;
                }
            }
            if(!printed){
                for (int j = i+1; j<arr.length;j++){
                    if(arr[i] == arr[j]){
                        System.out.println(arr[i]);
                        break;
                    }
                }
            }
        }
    }
}
