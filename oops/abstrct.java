package oops;

public abstract class abstrct {
    abstract void drive();
    void openwindow(){
        System.out.println("window open");
    }

}
class marutisuzuki extends abstrct{
     void drive(){
        System.out.println("drive implements");
    }
    // void openwindow(){
    //     System.out.println("window open in maruti suzuki");
    // }
}
class Main{
    public static void main(String[] args) {
        marutisuzuki obj=new marutisuzuki();
        obj.drive();
        obj.openwindow();
       // abstrct ab=new abstrct(); cannot able to make object of abstract class
    }
}
//to compulsion of any method to implement in child class abstract class is used
//compulsory to implement or(override) a body of abstrct method in the child class