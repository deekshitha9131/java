public class Exception1{
    public static void main(String[] args){
        try{
            int nums[] = {10,20,30};
            System.out.println(nums[5]);
            int result = 10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Arithematic problem");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        catch(Exception e){
            System.out.println("General exception");
        }
        finally{
            System.out.println("Finally block executred");
        }
    }
}