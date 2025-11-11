import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception 
    {
        Scanner tb = new Scanner (System.in);
        String reg_nr;
        String ägare;
        String färg;
        int vikt;
        int lastkapacitet;
        int sittplatser;
        int val;

        System.out.println("\n1.skapa bil \n2.skapa lastbil \n3.lista fordon");

        while(true)
        {
            try
            {
                System.out.println("Välj 1, 2 eller 3");   
                val = tb.nextInt();
                if(val < 1 || val > 3)
                {
                    System.out.println("För högt eller lågt");
                    continue;
                }
                tb.nextLine();
                break;
            } 
            catch (Exception e) 
            {
                System.out.println("inte bokstav.");
                continue;
            }
        }

        if (val == 1)
        {
            


        }


        


        



    }






public static int tryInt(Scanner tb, int invärde)
{
    while(true)
    {
        try 
        {
            invärde = tb.nextInt();

            tb.nextLine();
            return invärde;
        } 
        catch (Exception e) 
        {
            System.out.println("inte bokstav");
            continue;
        }
    }
}


public static String tryString(Scanner tb, String invärde)
{
    while(true)
    {
        try 
        {
            invärde = tb.nextLine();

            tb.nextLine();
            return invärde;
        } 
        catch (Exception e) 
        {
            System.out.println("Inte siffror");
            continue;
        }
    }
}
}


