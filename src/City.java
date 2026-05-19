import java.util.UUID;

/**
 * @author admin
 **/
class City{
    private static int id=1;
    String cityId;
    String name;
    double baseSurge;
    int activeRides;
    int availableDrivers;

    public City(String name){
        this.cityId="C"+id++;
        this.name=name;
        this.baseSurge=1.0;
        this.activeRides=0;
        this.availableDrivers=0;

    }
}