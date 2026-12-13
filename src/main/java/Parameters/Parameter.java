package Parameters;
public abstract class Parameter{
private final String name;
private final String unit;
private final double value;
private final double min;
private final double max;

public Parameter(String name,String unit, double value, double min, double max){
    if(value < min || value > max){
        throw new IllegalArgumentException(
            name + ("must be between") + min + ("and") + max + unit
        );
    }
    this.name = name;
    this.unit = unit;
    this.value = value;
    this.min = min;
    this.max = max;
} 

public Parameter(String name,String unit,double value){
    this.name = name;
    this.unit = unit;
    this.value = value;
    this.min = Double.NEGATIVE_INFINITY;
    this.max = Double.POSITIVE_INFINITY;
}   
    public abstract double toTableUnit();

    public String getName()
    {
        return name;
    }
    public String getUnit()
    {
         return unit;
    }
    public double getValue()
    {
        return value;
    }
    public double getMin()
    {
        return min;
    }
    public double getMax()
    { 
        return max;
    }
}