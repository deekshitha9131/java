class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
public class CustomeException {
    static void checkAge(int age) throws InvalidAgeException{
        if (age< 18){
            throw new InvalidAgeException("Age must be greater than 18");
        }
        System.out.println("Eligible to vote");
    }
    public static void main(String[] args){
        try{
            checkAge(16);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}