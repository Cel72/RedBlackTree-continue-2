import java.io.FileNotFoundException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class BackendDeveloperTests {
    	// Path to the small csv file
    //private String testCsvPath = "cars.csv";
    private String testCsvPath = "cars.csv";

    /**
     * Test Case 1: Read csv data file.
     * This method will read the small data file
     * Return true if there are four entries in the data file
     */
    @Test
    void testReadCsv() throws FileNotFoundException {
        // Instantiate a Backend with a Placeholder structure
        Backend backend = new Backend(new IterableMultiKeyRBT<>());
        // Import test CSV data into the backend
        backend.ReadCsv(testCsvPath);
        // Check the number of the car entries
	//System.out.println("-------------Test read csv---------------");
        assertEquals(2499, backend.numKeys());
    }
    /**
     * Test Case 2: Insert new Car.
     * This method will inset a new car and test the car entry numbers
     * Return true if there is one car entry
     */
    @Test
    void testInsertNewCar() {
        // Instantiate a Backend with a Placeholder structure
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        // Insert a new Car object
        Car car = new Car("Brand", "Model", 2023, 100,990000);
        backend.insertNewCar(car);
        // Check the number of car entry
        assertEquals(1, backend.numKeys());
    }

    /**
     * Test Case 3: Get a list of minimum mileage car entires.
     * This method will read the small data file
     * Return a list of car entries that has 39,590 mileage.
     */
    @Test
    void testListMinimumMileage() throws FileNotFoundException {
        // Instantiate a Backend with a Placeholder structure
	System.out.println("*********************Test Minimum Mileage ******************");
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        // Import test CSV data into the backend
        backend.ReadCsv(testCsvPath);
        // Find the minimum mileage cars
        List<CarEntry> result = backend.ListMinimumMilage();
        // Check the list is not empty
        assertFalse(result.isEmpty());

        // Check result has the minimum mileage car entry.
        //int expectedMinMileage = 39590;
        int expectedMinMileage = 0;
	for (CarEntry car : result) {
 //          System.out.println("Unit Test Car Brand: " + car.getBrand() + ", Model: " + car.getModel() + ", Mileage from Unit Test: " + car.getMileage());
	       	assertEquals(expectedMinMileage, car.getMileage());
        }
	System.out.println("*****************Test Minimum ends*********************");
    }
    /**
     * Test Case 4: Find car entries over certain threshold.
     * This method will read the small data file
     * Find list of car entries over 50,000
     * Return true if there are car entries in the result
     */
    @Test
void testListAboveThreshold() {
    System.out.println("----------------Test Above Threshold start--------------------");
	try {
        // Instantiate a Backend with a Placeholder structure
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        // Import test CSV data into the backend
        System.out.println("----------Reading CSV---------");
	backend.ReadCsv(testCsvPath);
        // Find cars with mileage greater than or equal to 999999
	System.out.println("Checking for cars with mileage >= " + 999999);
        List<CarEntry> result = backend.ListAboveThreshold(999999);
	System.out.println("Found " + result.size() + " cars above threshold.");
        // Check cars in result have mileage >= 999999.
        assertEquals(2, result.size());
	for (CarEntry car : result) {
            assertTrue(car.getMileage() >= 999999);
            System.out.println("-----------Above threshold car: "+ car.getMileage());
        }

	System.out.println("---------------Test above Threshold end-----------------");
    } catch (FileNotFoundException e) {
	    System.out.println("Error: " + e.getMessage());
        fail("Test data file not found.", e);
    }
}
@Test
void testListAboveThresholdIsolated() {
    System.out.println("^^^^^^^^^^^^^^^^^^^^^^Isolated Threshold Test start ^^^^^^^^^^^^^^");

    // Instantiate a Backend structure
    Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());

    // Manually insert a few CarEntry objects
    backend.insertNewCar(new Car("BrandA", "ModelA", 2023, 100, 800000)); 
    backend.insertNewCar(new Car("BrandB", "ModelB", 2023, 100, 1000000));
    backend.insertNewCar(new Car("BrandC", "ModelC", 2023, 100, 1200000)); 
    backend.insertNewCar(new Car("BrandD", "ModelD", 2023, 100, 750000)); 
    // Find cars with mileage greater than or equal to 999999
    List<CarEntry> result = backend.ListAboveThreshold(999999);
    System.out.println("Found " + result.size() + " cars above threshold.");

    // Check cars in result have mileage >= 999999.
    for (CarEntry car : result) {
        assertTrue(car.getMileage() >= 999999);
        System.out.println("-----------Above threshold car: "+ car.getMileage());
    }
    System.out.println("^^^^^^^^^^Isolated Tests ends ^^^^^^^^^^^");

    // Assertion to confirm the correct number of cars were returned
    assertEquals(2, result.size());
}


    /**
     * Test Case 5: Empty Backend Check
     * This method check that no car entry in the empty Backend
     * Return true if there is no car entry in the result
     */
    @Test
    void testEmptyBackend() {
        // Instantiate a Backend with a Placeholder structure
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        // Check car entry in empty Backend
        assertEquals(0, backend.numKeys());
    }

    /**
     * Test Case 6:
     * This method checks the Integration of the search lowest miles
     * Return True if the car brand is dodge.
     */
@Test
void testIntegrationLowestMileage() {
    try {
        // Instantiate Backend and Frontend Structure
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        backend.ReadCsv(testCsvPath);
    
        // Instantiate TextUI structure
        TextUITester test1 = new TextUITester("2\n");
       
        // Instantiate Frontend Structure
        Frontend frontend = new Frontend(backend);

        frontend.searchLowestMiles();
        // compare result from the console output
        String result1 = test1.checkOutput();
        System.out.println(result1);
        //assertTrue(result1.contains("Brand: dodge, Mileage: 39590"));
	assertTrue(result1.contains("Brand: ford, Mileage: 0")); 
    } catch (FileNotFoundException e) {
        fail("Test CSV file not found.");
    }
}
    /**
     * Test Case 7:
     * This method checks the Integration of the search for cars with mileage above the given threshold
     * Return True if the car brand is toyota.
     */
@Test
void testIntegrationThresholdAboveMileage() {
    try {
        // Instantiate Backend and Frontend Structure
        Backend backend = new Backend(new IterableMultiKeyRBT<CarEntry>());
        backend.ReadCsv(testCsvPath);
    
        // Instantiate TextUI structure
    //    TextUITester test1 = new TextUITester("3\n274117\n");
      TextUITester test1 = new TextUITester("3\n999999\n"); 
        // Instantiate Frontend Structure
        Frontend frontend = new Frontend(backend);

          frontend.searchGreaterThanOrEqualTo(999999);
        // compare result from the console output
        String result1 = test1.checkOutput();
        System.out.println("----------Integration-------output is"+result1);
        assertTrue(result1.contains("Brand: ford, Mileage: 999999"));

    } catch (FileNotFoundException e) {
        fail("Test CSV file not found.");
    }
}

/**
     * Test Case 8:
     * This method checks the Frontend output for Main display
     * Return True if the car brand is toyota.
     */

    @Test
    void testBackendDeveloperMainMenuDisplay() {
        TextUITester tester = new TextUITester("4\n");
        Frontend frontend = new Frontend(new Backend(new IterableMultiKeyRBT<CarEntry>()));
        frontend.mainMenu();
        String output = tester.checkOutput();
        assertTrue(output.contains("1. Load File"));
        assertTrue(output.contains("4. Exit program"));
    }

    /**
     * Test Case 9:
     * This method checks the Frontend output for invalid input
     * Return True if the car brand is toyota.
     */
    @Test
    void testBackendDeveloperInvalidMenuChoice() {
        TextUITester tester = new TextUITester("a\n4\n"); 
        Frontend frontend = new Frontend(new Backend(new IterableMultiKeyRBT<CarEntry>()));
        frontend.mainMenu();
        String output = tester.checkOutput();
        assertTrue(output.contains("Invalid selection"));
    }




}
