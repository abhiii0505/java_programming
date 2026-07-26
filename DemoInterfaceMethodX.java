interface Circle
{
    //Characteristics  //public static final
    float PI = 3.14f; 

    // Behaviours (Public Abstract)

    float Area(float Radius);
    float circumference(float Radius);
}

class Marvellous implements Circle
{
   public float Area(float Radius)
    {
        return Circle.PI * Radius * Radius;

    }
    public float circumference(float Radius)
    {
        return 2*Circle.PI * Radius;
    }
}
class DemoInterfaceMethodX
{
    public static void main(String A[]) 
    {
        //Circle cobj =new Circle(); //Error because we cannot create object in interface not allowed

        Marvellous mobj =new Marvellous();
        float Ret = 0.0f;
        
        Ret = mobj.Area(10.5f);
        System.out.println("Area is :"+Ret);

        Ret= mobj.circumference(10.5f);
        System.out.println("Circumference is:"+Ret);
    }
}