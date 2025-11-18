import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class Backend implements BackendInterface {

    private IterableMultiKeySortedCollectionInterface<CarEntry> carTree;

    public Backend(IterableMultiKeySortedCollectionInterface<CarEntry> tree) {
        this.carTree = tree;
    }
    /**
     * Read data from CSV through path name
     * @param path the path name of the data file
     * @throws FileNotFoundException if the data file is not available
     */
        public void ReadCsv(String csvPath) throws FileNotFoundException {
        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if(values.length >= 6) {
                    CarEntry car = new Car(
                            values[1].trim(),
                            values[2].trim(),
                            Integer.parseInt(values[3].trim()),
                            Integer.parseInt(values[0].trim()),
                            (int) Float.parseFloat(values[5].trim()));
                    //carTree.insertSingleKey(car);
		    boolean success = carTree.insertSingleKey(car);
                    if (!success) {
                        System.out.println("Failed to insert entry: " + car.getBrand() + ", Mileage: " + car.getMileage());
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new FileNotFoundException("File not found or error reading the file.");
        }
    }

    /**
     * Get a list of cars with minimum mileage
     * @return a list of cars of minimum mileage
     */
    @Override
    public ArrayList<CarEntry> ListMinimumMilage() {
//     System.out.println("Initial minimum mileage threshold: " + minMileage);

        System.out.println("Attempting to retrieve the car with the lowest mileage...");

        Iterator<CarEntry> iterator = carTree.iterator();
        int minMileage = Integer.MAX_VALUE;
        ArrayList<CarEntry> minMileageCars = new ArrayList<>();

        if(iterator.hasNext()) {
            System.out.println("First item from iterator: " + iterator.next());
            // Reset the iterator so the loop isn't affected.
            iterator = carTree.iterator();
        }

        while (iterator.hasNext()) {
            CarEntry car = iterator.next();
            //      System.out.println("Iterating over Car Brand: " + car.getBrand() + ", Model: " + car.getModel() + ", Mileage: " + car.getMileage());

            if (car.getMileage() < minMileage) {
                minMileage = car.getMileage();
                minMileageCars.clear();
                minMileageCars.add(car);

                //        System.out.println("New minimum mileage found: " + minMileage);
                //      System.out.println("Current car(s) with minimum mileage: " + minMileageCars);
            } else if (car.getMileage() == minMileage) {
                minMileageCars.add(car);
                //    System.out.println("Additional car with minimum mileage: " + car);
            }

        }

        System.out.println("Final car(s) with minimum mileage: " + minMileageCars);
        return minMileageCars;
    }


    /**
     * Get a list of cars with mileage at or above a specified limit
     * @param bound the specified limit for the mileage
     * @return a list of cars with specified limit in mileage
     */
    @Override
    public ArrayList<CarEntry> ListAboveThreshold(Integer bound) {
        Iterator<CarEntry> iterator = carTree.iterator();
        ArrayList<CarEntry> aboveThresholdCars = new ArrayList<>();
        while (iterator.hasNext()) {
            CarEntry car = iterator.next();
            //System.out.println("Checking car with mileage: " + car.getMileage());

            if (car.getMileage() >= bound) {
                aboveThresholdCars.add(car);
            }
        }
        return aboveThresholdCars;
    }

    /**
     * Insert a car into the list of car collection
     * @param Car object that needs to be inserted into the collection
     */

    @Override
    public boolean insertNewCar(CarEntry car) {
        System.out.println("Inserted: " + car);

        return carTree.insertSingleKey(car);
    }

    /**
     * Return the number of car collection
     */
    public int numKeys() {
        return carTree.numKeys();
    }
    public static void main(String[] args) {
        Backend backend = new Backend(new IterableMultiKeyRBT<>());
        Frontend frontend = new Frontend(backend);
        frontend.mainMenu();
    }

}  
