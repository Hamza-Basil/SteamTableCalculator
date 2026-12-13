package Parameters;
public class Enthalpy extends Parameter{
    public Enthalpy(double value,String unit){
        double min;
        double max;
        if (unit.equals("kJ/kg")){
            min = -0.03;
            max = 7717.5;
        }
        else if(unit.equals("J/kg")){
            min = -30;
            max = 7717500;
        }
        else {
                throw new IllegalArgumentException("Unknown enthalpy unit: " + unit);
            }
        
        super("Enthalpy",unit,value,min,max);
    }
        @Override
    public double toTableUnit(){
                return switch (getUnit()) {
                case "kJ/kg" -> getValue();
                case "J/kg"  -> getValue()/1000;
                default      -> 0;
            };
}}