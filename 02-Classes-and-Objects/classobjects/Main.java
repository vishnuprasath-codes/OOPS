package classobjects;

public class Main {
    public void fullThrottle(){
        System.out.println("car is running at full speed");
    }
    public void speed(int maxSpeed){

        System.out.println("the speed of the car is " + maxSpeed);
    }
    public static void main(String[] args) {
        Main mycar= new Main();
        mycar.fullThrottle();
        mycar.speed(100);
    }
    
}
