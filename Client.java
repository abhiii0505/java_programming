// User defined package import

import PPA.Marvellous;
import PPA.Infosystem;
import PPA.LB.Pune;


class Client 
{
    public static void main(String A[]) 
    {
        Marvellous mobj =new Marvellous();
        Infosystem Iobj = new Infosystem();
        Pune pobj = new Pune();

        System.out.println("Inside main of client");
        mobj.fun();
        Iobj.gun();
        pobj.sun();

    }
}