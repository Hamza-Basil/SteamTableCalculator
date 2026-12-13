package Parameters;
public class SpVolume extends Parameter{


public SpVolume(double value){
    double min = 0.00080913;
    double max = 205.991;
    super("Specific Volume","M^3/kg^2",value,min,max);
}
@Override
public double toTableUnit(){
            return getValue();
        };
}