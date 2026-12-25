package classobjects.constructor;

public class Main {
    int modelYear;
    String modelName;

    public Main(int year, String name){
        modelYear=year;
        modelName=name;
    }
    public static void main(String[] args) {
        Main mycar=new Main(1995,"sedan");
        System.out.println(mycar.modelYear);
        System.out.println(mycar.modelName);

    }
}

/*
Instance variable	Constructor parameter
-------------------------------------------
modelYear	        year
modelName	        name
*/
