public class CountWords {
    public static void main(String[] args){
        String str = "Hello java is easy";
        str = str.trim();
        if(str.isEmpty()){
            System.out.println(0);
        }
        else{
            String[] words = str.split("\\s+");
            System.out.println(words.length);
        }
    }
}