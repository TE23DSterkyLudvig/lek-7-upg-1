public class Vägfordon 
{
    protected String reg_nr;
    protected String ägare;
    protected String färg;
    protected int vikt;


    public Vägfordon(String reg_nr, String ägare, String färg, int vikt)
    {
        if(reg_nr == null || reg_nr.trim().isEmpty())
        {
            throw new IllegalArgumentException("inte tom");
        }
        if(ägare == null || ägare.trim().isEmpty())
        {
            throw new IllegalArgumentException("inte tom");
        }
        if(färg == null || färg.trim().isEmpty())
        {
            throw new IllegalArgumentException("inte tom");
        }
        if(vikt <= 0){
             throw new IllegalArgumentException("vikt inte under eller lika med 0");
        }
        
        this.reg_nr = reg_nr;
        this.ägare = ägare;
        this.färg = färg;
        this.vikt = vikt;
    }

    public String getFärg() {
        return this.färg;
    }
    public String getReg_nr() {
        return this.reg_nr;
    }
    public int getVikt() {
        return this.vikt;
    }
    public String getÄgare() {
        return this.ägare;
    }

    public void setReg_nr(String reg_nr)
    {
        if(reg_nr.matches("&quot;[A-Za-z]{3}+[0-9]{3}+&quot"))
        {
            throw new IllegalArgumentException("fel reg nummer");
        }
        this.reg_nr = reg_nr;
    }

    @Override
    public String toString()
    {
        return "reg nummer:" + this.reg_nr + "\nägare:" + this.ägare  +  "\nFärg:" + this.färg + "\nvikt:" + this.vikt;
    }

}
