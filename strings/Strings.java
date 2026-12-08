public class Strings{
    public static void main(String[] args){
        String text = "Hello World!";
        System.out.println("length:"+text.length());
        System.out.println("Character at index 1: "+text.charAt(1));
        System.out.println("Uppercase: "+text.toUpperCase());
        System.out.println("Lowercase: "+text.toLowerCase());
        // removes leading and trailing spaces from the string
        System.out.println("Trimmed: "+text.trim()); 

        System.out.println("Substring: "+text.substring(0,8));
        System.out.println("Is empty: "+text.isEmpty());
        System.out.println("Replace 'World' with 'Java': "+text.replace("World", "Java"));
        System.out.println("Concatenate with ' Programming': "+text.concat(" Programming"));
        System.out.println("Hi ".repeat(3));
        System.out.println("Replace first 'l' with 'L': "+text.replaceFirst("l", "L"));
        int num = 123;
        String result = String.valueOf(num);
        System.out.println("String representation of " + num + ": " + result);
    }
}