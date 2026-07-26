import java.util.Scanner;


class DynamicMemoryio
{
    public static void main(string A[])
    {
        Scanner sobj = new Scanner(System.in);
        int Size=0;
        int i =0;
        
        System.out.println("Enter number of elements:");

        Size= sobj.nextInt();

        //Dyanamic memory allocation
        float Marks[] = new float[size];

        //Use the memory

        System.out.println("Enter your Marks");

        for(i=0; i<Size; i++)
        {
            Marks[i] = sobj.nextFloat();
        }
        System.out.println("Entered Marks are");

        for(i=0; i<Size; i++)
        {
            System.out.println(Marks[i]);
        }

        Marks = null;
        System.gc();





    }

}