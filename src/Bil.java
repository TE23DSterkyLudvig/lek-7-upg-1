public class Bil extends Vägfordon 
{
    private int lastkapacitet;


    public Bil(String reg_nr, String ägare, String färg, int vikt, int lastkapacitet)
    {
        if ( lastkapacitet <= 0 )
        {
            throw new IllegalArgumentException("För lite lastkapacitet");
        }

        super(reg_nr, ägare,färg,vikt);
        this.lastkapacitet = lastkapacitet;
    }

    @Override
    public String toString()
    {
         return "reg nummer:" + this.reg_nr + "\nägare:" + this.ägare  +  "\nFärg:" + this.färg + "\nvikt:" + this.vikt + "\nlastkapacitet:" + this.lastkapacitet;
    }


}
