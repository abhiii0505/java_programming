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
    // Errpr due to missing body of area and circumference
}
class DemoInterfaceMethod
{
    public static void main(String A[]) 
    {
         Marvellous mobj =new Marvellous();  
    }
}