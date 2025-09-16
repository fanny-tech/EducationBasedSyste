public class Car {
    public int carAge;
    public String name;

    public Car(){
        this.carAge =  2000;
        this.name = " lambogin";

    }
    public Car(String name , int age){
        this.carAge = age;
        this.name = name;

    }

    public void carThing() {
        System.out.println("the car name :"+ name + " and was made in "+ carAge);
    }
}
