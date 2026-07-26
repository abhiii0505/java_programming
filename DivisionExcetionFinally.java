import java.util.*;

class DivisionExcetionFinally
{
    public static void main(String A[]) 
    {
        Scanner sobj = new Scanner(System.in);

        int No1=0, No2=0, Ans= 0;

        System.out.println("Enter first No");
        No1= sobj.nextInt();

        
        System.out.println("Enter Second No");
        No2= sobj.nextInt();

        try{
            System.out.println("Inside try block");
            Ans= No1/No2;
        }
        catch(ArithmeticException aobj)
        {
            System.out.println("Inside Catch block");
            System.out.println("Excetion occured"+aobj);
        }
        catch(Exception eobj)
        {
            System.out.println("Inside generic catch:"+eobj);
        }
        finally
        {
            System.out.println("Inside Finally block");
            sobj = null;   // Resource Deallocation
        }
        System.out.println("Division is:"+Ans);

    }
}