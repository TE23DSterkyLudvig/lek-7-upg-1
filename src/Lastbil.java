public class Lastbil extends Vägfordon {

    private int sittplatser;

    public Lastbil(String reg_nr, String ägare, String färg, int vikt, int sittplatser)
    {
        if(sittplatser <= 0 || sittplatser > 6)
        {
            throw new IllegalArgumentException("Inte högre än 6 eller 0 samt under");
        }
        
        super(reg_nr, ägare, färg, vikt);
        this.sittplatser = sittplatser;
    }


    public String toString()
    {
        return "reg nummer:" + this.reg_nr + "\nägare:" + this.ägare  +  "\nFärg:" + this.färg + "\nvikt:" + this.vikt  + "\nsittplatser:" + this.sittplatser;
    }
    
}
