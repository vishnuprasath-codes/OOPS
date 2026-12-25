package classobjects;

public class person {
    String city="London";
    int population=9000000;

    public static void display(){
        person myobj=new person();
        System.out.println(myobj.city);
        System.out.println(myobj.population);
    }
    public static void main(String[] args) {
        
        display();
    }
    
}
