//VASILIKI MARIA BALASKA 4883
import java.util.Scanner;
class Player{
    private Shape[] shapeStack;
    private int playerPoints;
    private int top;

    public Player(int stackSize){
        shapeStack = new Shape[stackSize];
        this.top = shapeStack.length -1;
        this.playerPoints = 0;

    }

    public int getPlayerPoints(){
        return playerPoints;
    }
    
    public void playShape(Shape shape){
        Scanner input = new Scanner(System.in);
        System.out.println("Do you want to keep this shape, yes or no? "+shape);
        String answer = input.nextLine();

        if(answer.equals("yes")){
            if(top >= 0 ){
                shapeStack[top--] = shape;
                playerPoints += shape.computePoints();
                

            }
            

        }
        else{
            top--;
        }


    }
    
    public boolean isStackFull(){
        return top == 0 ;
    }
    
    public void printStack(){
         System.out.println("Current stack: ");
        for(int i = 0; i < shapeStack.length; i++ ){
            if( i > top){
            System.out.println(i+":"+shapeStack[i]+":"+getPlayerPoints());
            }
        }
        

    }


}
