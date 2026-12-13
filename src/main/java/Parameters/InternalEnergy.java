package Parameters;
public class InternalEnergy extends Parameter{
    public InternalEnergy(double value,String unit){
        double min;
        double max;
        if (unit.equals("kJ/kg")){
            min = -11.05;
            max = 6327.9;
        }
        
        else if (unit.equals("J/kg")){
            min = -11050;
            max = 6327900;
        }
        else {
                throw new IllegalArgumentException("Unknown internal energy unit: " + unit);
            }
        super("Internal Energy",unit,value,min,max);
    }
    @Override
    public double toTableUnit(){
                return switch (getUnit()) {
                case "kJ/kg" -> getValue();
                case "J/kg"  -> getValue()/1000;
                default      -> 0;
            };
    }
}

