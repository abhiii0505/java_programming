class Base
{
    public int i;

    public Base(int no)
    {
        System.out.println("inside Base constructor");
        this.i=no;
    }


    public void fun()
    {
        System.out.println("Inside base fun");
    }
}


class Derived extends Base
{
    public int i;

    public Derived()
    {
        super(11);     // explicit call to base constructor
        System.out.println("Insuide derived constuctor");
        this.i=21;
        
    }

    public void gun()
    {
        System.out.println("Inside gun of derived");
        System.out.println("Value of i :"+i);
        System.out.println("Value of i from base :"+super.i);
    }
}


class SuperDemoX
{
    public static void main(String A[])
    {
        Derived  dobj = new Derived(); 

        dobj.gun();
    }
}