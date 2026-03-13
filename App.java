public class App {
    public static void main(String[] args){

        Elevator elev1 = new Elevator(7);

        Elevator elev2 = new Elevator(-1,6);

        elev1.callFrom(2);

        System.out.println("The level i want to go is 5");
        elev1.goTo(5);

        elev2.callFrom(1);

        System.out.println("The level i want to go is 3");
        elev2.goTo(3);
    }
}
