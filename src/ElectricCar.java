public class ElectricCar extends Car {

    private int batteryCapacity;

    public ElectricCar(String marka, String model, int rokProdukcji, int batteryCapacity){
        super(marka, model, rokProdukcji);
        this.batteryCapacity = batteryCapacity;
    }
    public void info(){
        super.info();
        System.out.println("Battery Capacity: " + batteryCapacity);
    }
    void start(){
        System.out.println("ElectricCar is starting silently");
    }
    void stop(){
        System.out.println("ElectricCar is stoping silently");
    }
}
