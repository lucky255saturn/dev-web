public class Aeroport {
    //attributs
    private String IATA;
    private String Name;
    private String Country;
    private double Latitude;
    private double Longitude;
    //constructeur
    public Aeroport (String IATA,String Name,String Country,double Latitude,double Longitude){
        this.IATA=IATA;
        this.Name=Name;
        this.Country=Country;
        this.Latitude=Latitude;
        this.Longitude=Longitude;
    }
    public double getLatitude(){
        return Latitude;
    }
    public String getIATA(){
        return IATA;
    }
    public String getName(){
        return Name;
    }
    public String getCountry(){
        return Country;
    }
    public double getLongitude(){
        return Longitude;
    }
    @override

    public String toString(){
        return IATA+"Aeroport:"+Name+"Longitude":Longitude;
    }


}
