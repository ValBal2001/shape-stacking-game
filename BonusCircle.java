//VASILIKI MARIA BALASKA 4883

public class BonusCircle extends Circle {
    private int bonus;

    public BonusCircle (String shapeType,int boundingRetangle,int bonus){
        super(shapeType,boundingRetangle);
        this.bonus = bonus;
    }

    public int computePoints(){
        return super.computePoints() + bonus;
    }
    
    public String toString(){
        return super.toString() +" ("+bonus+")";
    }
}