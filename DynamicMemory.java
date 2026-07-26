import java.util.Scanner;


class DynamicMemory
{
    public static void main(string A[])
    {
        Scanner sobj = new Scanner(System.in);
        int size=0;
        
        System.out.println("Enter number of elements:");

        size= sobj.nextInt();

        //Dyanamic memory allocation
        float Marks[] = new float[size];

        //Use the memory

        Marks = null;
        System.gc();





    }

}