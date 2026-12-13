package Parameters;
public class Density extends Parameter{

public Density(double value,String unit){
    double min = 0.009532;
    double max = 1253.9;
    super("Density",unit,value,min,max);
}
@Override
public double toTableUnit(){
            return getValue();
        };

}