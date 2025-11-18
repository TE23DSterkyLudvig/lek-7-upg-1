import java.util.Scanner;
import java.util.ArrayList;
public class App {
    public static void main(String[] args) throws Exception 
    {
        Scanner tb = new Scanner (System.in);
        String reg_nr = "";
        String ägare = "";
        String färg = "";
        int vikt = 0;
        int lastkapacitet = 0;
        int sittplatser = 0;
        int val = 0;

        ArrayList<Vägfordon> fordon = new ArrayList<Vägfordon>();
        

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
            reg_nr = tryString(tb, reg_nr, "reg_nr" );
            ägare = tryString(tb, ägare, "ägare" );
            färg = tryString(tb, färg, "färg" );
            vikt = tryInt(tb, vikt, "vikt" );
            lastkapacitet = tryInt(tb, lastkapacitet, "lastkapacitet" );

            Bil bil = new Bil(reg_nr, ägare,färg,vikt,lastkapacitet);
            fordon.add(bil);


        }
        if (val == 2)
        {
            reg_nr = tryString(tb, reg_nr, "reg_nr" );
            ägare = tryString(tb, ägare, "ägare" );
            färg = tryString(tb, färg, "färg" );
            vikt = tryInt(tb, vikt, "vikt" );
            sittplatser = tryInt(tb, sittplatser, "sittplatser" );

            Lastbil lastbil = new Lastbil(reg_nr, ägare,färg,vikt,sittplatser);

            fordon.add(lastbil);


        }
        if (val == 3)
        {

            for (int index = 0; index < fordon.size(); index++) 
            {
                System.out.println(fordon.get(index));
            }

        }


        


        



    }






public static int tryInt(Scanner tb, int invärde, String sås)
{
    while(true)
    {
        try 
        {
            System.out.println("ange " + sås + ":");
            invärde = tb.nextInt();

            tb.nextLine();
            return invärde;
        } 
        catch (Exception e) 
        {
            System.out.println("inte bokstav");
            tb.nextLine();
            continue;
        }
    }
}


public static String tryString(Scanner tb, String invärde, String sås)
{
    while(true)
    {   System.out.println("ange "+ sås + ":");
        invärde = tb.nextLine();
        try 
        {

             Integer.parseInt(invärde);

             System.out.println("skriv ej siffror");

             continue;
        } 
        catch (NumberFormatException e){
            System.out.println("okej, returnerar:" + invärde);
            return invärde;

        }
    }
}
}


