 final class Demo 
{
    public final int i;
    public int j;

    public Demo
    {
        public void fun()
        {
            System.out.println("Inside demo fun");
        }

        public void gun()
        {
            System.out.println("Inside demo gun");
        }
    }
    
}
class Hello extends Demo //error
{
    public void gun()
    {
        System.out.println("Inside Hello gun");
    }
}
class Final_Class
{
    public static void main(String A[]) 
    {


        Hello hobj= new Hello(); 
         
        
    }
}