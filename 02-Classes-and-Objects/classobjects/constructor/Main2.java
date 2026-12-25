package classobjects.constructor;
//using this keyword
public class Main2 {
    int modelYear;
    String modelName;

    public Main2(int modelYear, String modelName){
        this.modelYear=modelYear;
        this.modelName=modelName;
    }

    public static void main(String[] args) {
        Main2 mycar=new Main2(1888, "mustang");
        System.out.println(mycar.modelYear+" "+mycar.modelName);
    }
    
}

/*
Expression	          Meaning
-----------------------------------------------------------------
this.modelYear	      Instance variable of the current object
modelYear	          Constructor parameter
this.modelName	      Instance variable of the current object
modelName	          Constructor parameter
*/