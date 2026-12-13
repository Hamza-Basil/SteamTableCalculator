package Parameters;
public class Pressure extends Parameter{

public Pressure(double value,String unit){
    double min;
    double max;
    if (unit.equals("Pa")){
        min = 611.657;
        max = 1000000000;
    }
    
    else if (unit.equals("kPa")){
        min = 0.611657;
        max = 1000000;
    }
    else if (unit.equals("MPa")){
        min = 0.000611657;
        max = 1000;
    }
    else if (unit.equals("GPa")){
        min = 0.0000000611657;
        max = 1;
    }
    else {
            throw new IllegalArgumentException("Unknown pressure unit: " + unit);
        }
    super("Pressure",unit,value,min,max);
}
@Override
public double toTableUnit(){
            return switch (getUnit()) {
            case "Pa"  -> getValue()/1000000;
            case "kPa" -> getValue()/1000;
            case "MPa" -> getValue();
            case "GPa" -> getValue()*1000;
            default    -> 0;
        };
}
}