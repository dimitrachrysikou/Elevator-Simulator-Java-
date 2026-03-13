public class Elevator {
    private final int minLevel;
    private final int maxLevel;
    private int curLevel;  


    public Elevator(int maxLevel){
        this.minLevel = 0;
        this.maxLevel = maxLevel;
        this.curLevel = minLevel;
    }

    public Elevator(int minLevel,int maxLevel){
        this.minLevel = minLevel;
        this.maxLevel = maxLevel;
        this.curLevel = minLevel;
    }

    public int getCurrentLevel(){
        return curLevel;
    }

    public void callFrom(int level){
        System.out.println("The elevator was called from level " + level);
        
        if(level==curLevel){
            System.out.println("The elevator is on the same level");
        }
        else{
            goTo(level);
        }
    }

    public void goTo(int level){
        if(level<minLevel || level>maxLevel){
            System.out.println("Error");
        }
        else if(level>=minLevel && level<=maxLevel){
            if(level>curLevel){
                moveup(level);
            }
            else{
                movedown(level);
            } 

            curLevel=level;
            System.out.println("The elevator went to the level" + curLevel);
        }
    }


    private void moveup(int level){
        System.out.println("Going up");
        while(curLevel<level){
            curLevel++; 
            System.out.println("Now at level " + curLevel);
        }
    }

    private void movedown(int level){
        System.out.println("Going down");
        while(curLevel>level){
            curLevel--; 
            System.out.println("Now at level " + curLevel);
        }
    }
    
   
}
