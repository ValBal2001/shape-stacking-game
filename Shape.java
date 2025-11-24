//VASILIKI MARIA BALASKA 4883

public abstract  class Shape{
    
    private String shapeType;
    private int boundingRetangle;
     //if i don't put shapeType in constructor arguments i can't use it in shape classes such a square. To put string "square" for example in super
     //i need to put String shapeType in constructor arguments otherwise there's an error.
    public Shape(String shapeType,int boundingRetangle){
        this.boundingRetangle = boundingRetangle;
        this.shapeType = shapeType;
    }

    public int getBoundingRetangle(){
        return boundingRetangle;
    }
    
    public  abstract double  computeArea();

    public int computePoints(){
        return (int) computeArea();
    }

    public boolean sameArea(Shape other){
        return this.computeArea() == other.computeArea();
    }

    public boolean sameType(Shape other){
        return this.shapeType.equals(other.shapeType);
    }

    public String toString(){
        return "type: "+shapeType+" area: "+computeArea();
    }




}