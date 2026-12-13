package Parameters;
public class Temperature extends Parameter{

public Temperature(double value,String unit){
    double min;
    double max;
    if (unit.equals("°C")){
        min = 0;
        max = 2000;
    }
    
    else if (unit.equals("°K")){
        min = 273.15;
        max = 2273.15;
    }
    else if (unit.equals("°F")){
        min = 32;
        max = 3632;
    }
    else {
            throw new IllegalArgumentException("Unknown temperature unit: " + unit);
        }
    super("Temperature",unit,value,min,max);
}
@Override
public double toTableUnit(){
            return switch (getUnit()) {
            case "°C" -> getValue();
            case "°K" -> getValue()-273.15;
            case "°F" -> (getValue()-32)*5/9;
            default   -> 0;
        };
}}