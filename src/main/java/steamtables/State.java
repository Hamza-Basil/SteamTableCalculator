package steamtables;

public class State {
    private final double P;
    private final double T;
    private final double v;
    private final double u;
    private final double h;
    private final double s;
    private final String phase;

    public State(double P, double T, double v, double u, double h, double s, String phase) {
        this.P = P;
        this.T = T;
        this.v = v;
        this.u = u;
        this.h = h;
        this.s = s;
        this.phase = phase;
    }

    public double getP(){
        return P;
        }
    public double getT(){
        return T; 
        }
    public double getV(){
        return v; 
        }
    public double getU(){
        return u; 
        }
    public double getH(){
        return h; 
        }
    public double getS(){
        return s; 
        }
    public String getPhase(){
        return phase; 
        }

}