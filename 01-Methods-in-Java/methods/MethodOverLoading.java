package methods;
public class MethodOverLoading{
    //Multiple function of same name- they can exist if the parameters different
    public static void main(String[] args){
        fun(67);
        fun("vishnu");
    }
    public static void fun(int a){
        System.out.println(a);
    }
    public static void fun(String Name){
        System.out.println(Name);
    }
}