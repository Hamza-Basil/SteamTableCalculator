package Parameters;
public class Quality extends Parameter{

public Quality(double value,String unit){
    double min = 0;
    double max = 1;
    super("Quality",unit,value,min,max);
}
@Override
public double toTableUnit(){
            return getValue();
        };

}