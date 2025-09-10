
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CarFileUtils {
    public static void saveCarsToFile(List<Car> cars, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Car car : cars) {
                bw.write(car.toCsv());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error saving Cars to file " + e.getMessage());
        }
    }

    public static List<Car> loadCarsFromFile(String filename) {
        List<Car> cars = new ArrayList<Car>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                cars.add(new Car(line));
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading Cars from " + e.getMessage());
        }
        return cars;
    }

    public static void saveCarsFileFromTxt(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String carName = parts[0];
                String model = parts[1];
                int year = Integer.parseInt(parts[2]);
                System.out.println(carName + " " + model + " " + year);
            }
            } catch(IOException e){
                System.err.println("Błąd odczytu pliku: " + e.getMessage());
            }
        }

        public static List<Car> loadCarsFile(String filename){
        List<Car>cars = new ArrayList<>();
        try(BufferedReader br = new BufferedReader((new FileReader(filename)))){
            String line = br.readLine();
            while((line=br.readLine())!= null){
                String[] parts = line.split(",");
                String carName = parts.length>0 ? parts[0]:"";
                String model = parts[1];
                int year =0;
                if(parts.length > 2){
                    try{
                        year = Integer.parseInt(parts[2]);
                    }catch(NumberFormatException e){
                        year = 0;
                    }
                }
                cars.add(new Car(carName,model,year));
            }
        }catch (IOException e){
            System.out.println("Blad odczytu pliku: " + e.getMessage());
        }
        return cars;
        }
    }



