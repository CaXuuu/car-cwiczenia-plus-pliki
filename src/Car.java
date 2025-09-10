import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Car extends Vehicle{
    private String marka;
    private String model;
    private int rokProdukcji;

    public Car(String marka, String model, int rokProdukcji) {
        this.marka = marka;
        this.model = model;
        this.rokProdukcji = rokProdukcji;
    }
    public Car(String marka, String model) {
        this.marka = marka;
        this.model = model;
        this.rokProdukcji = 0;
    }
    public Car(String marka) {
        this.marka = marka;
        this.rokProdukcji = 0;
        this.model="";
    }


    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRokProdukcji() {
        return rokProdukcji;
    }

    public void setRokProdukcji(int rokProdukcji) {
        this.rokProdukcji = rokProdukcji;
    }

    public void info(){
        System.out.println("Marka:"+getMarka() + " Model:" + getModel() + " Rok produkcji:" + getRokProdukcji());
    }
    void start(){
        System.out.println("Car is starting");
    }
    void stop(){
        System.out.println("Car is stopping");
    }



    @Override
    public String toString() {
        return "Car{" +
                "marka='" + marka + '\'' +
                ", model='" + model + '\'' +
                ", rokProdukcji=" + rokProdukcji +
                '}';
    }
    public String toCsv() {
        return marka + ";" + model + ";" + rokProdukcji;
    }
}
