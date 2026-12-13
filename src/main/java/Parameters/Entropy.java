package Parameters;
public class Entropy extends Parameter{
    public Entropy(double value,String unit){
        double min;
        double max;
        if (unit.equals("kJ/kg")){
            min = -0.17446;
            max = 12.615;
        }
        else if(unit.equals("J/kg")){
            min = -174.46;
            max = 12615;
        }
        else {
                throw new IllegalArgumentException("Unknown entropy unit: " + unit);
            }
        
        super("Entropy",unit,value,min,max);
    }
        @Override
    public double toTableUnit(){
                return switch (getUnit()) {
                case "kJ/kg" -> getValue();
                case "J/kg"  -> getValue()/1000;
                default      -> 0;
            };
}}