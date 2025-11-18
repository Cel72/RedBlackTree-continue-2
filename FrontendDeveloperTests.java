import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.InputStream;
import java.util.Scanner;

public class FrontendDeveloperTests {
  /**
   * Tests the mainMenu method to see if it functions correctly
   */
  @Test
  public void mainMenuTest() {
    TextUITester tester1 = new TextUITester("1");
Frontend frontend = new Frontend(new BackendPlaceholderFrontend());
    frontend.mainMenu();

    String output1 = tester1.checkOutput();

    if(output1.startsWith("1. Load file\n" +
        "2. Search for the car with lowest miles\n" +
        "3. Search for cars with more than a specified amount of miles\n" +
        "4. Exit program")) {
    }

    else {
      Assertions.fail("Failed main menu test");
    }
    TextUITester tester2 = new TextUITester("l");

    frontend.mainMenu();

    String output2 = tester2.checkOutput();

    if(output2.startsWith("Use a valid input")) {
    }

    else {
      Assertions.fail("Failed main menu test");
    }
  }
  /**
   * Tests the load method to see if it functions correctly
   */
  @Test
  public void loadFileTest() {
    TextUITester tester1 = new TextUITester("1\n1");
    Frontend frontend = new Frontend(new BackendPlaceholderFrontend());
    frontend.loadFile();

    String output1 = tester1.checkOutput();

    if(output1.startsWith("Choose a file of cars to use") && output1.contains("Loaded file 1")) {
    }

    else {
      Assertions.fail("Failed loadFile test");
    }
    TextUITester tester2 = new TextUITester("d");

    frontend.loadFile();

    String output2 = tester2.checkOutput();

    if(output2.startsWith("Choose a valid command")) {
    }

    else {
      Assertions.fail("Failed loadFile test");
    }
    TextUITester tester3 = new TextUITester("1\nd");

    frontend.loadFile();

    String output3 = tester3.checkOutput();

    if(output3.startsWith("Choose a valid file number")) {
    }

    else {
      Assertions.fail("Failed loadFile test");
    }
  }
  /**
   * Tests the searchLowestMiles method to see if it functions correctly
   */
  @Test
  public void searchLowestMilesTest() {
    TextUITester tester1 = new TextUITester("2");
    Frontend frontend = new Frontend(new BackendPlaceholderFrontend());
    frontend.searchLowestMiles();

    String output1 = tester1.checkOutput();

    if(output1.startsWith("[Audi, S5, 2023, $90,000, 50 Miles]")) {
    }

    else {
      Assertions.fail("Failed lowest miles test");
    }
    TextUITester tester2 = new TextUITester("q");

    frontend.searchLowestMiles();

    String output2 = tester2.checkOutput();

    if(output2.startsWith("Choose a valid command")) {
    }

    else {
      Assertions.fail("Failed lowest miles test");
    }
  }

  /**
   * Tests the searchGreaterThanOrEqualTo method to see if it functions correctly
   */
  @Test
  public void searchGreaterThanOrEqualToTest() {
    TextUITester tester1 = new TextUITester("3\n90000");
    Frontend frontend = new Frontend(new BackendPlaceholderFrontend());
    frontend.searchGreaterThanOrEqualTo(90000);

    String output1 = tester1.checkOutput();

    if(output1.startsWith("[Honda, Pilot, 2023, $55,000, 90000 Miles]")) {
    }

    else {
      Assertions.fail("Failed searchGreaterThanOrEqualTo test");
    }
    TextUITester tester2 = new TextUITester("d");

    frontend.searchGreaterThanOrEqualTo(90000);

    String output2 = tester2.checkOutput();

    if(output2.startsWith("Choose a valid command")) {
    }

    else {
      Assertions.fail("Failed searchGreaterThanOrEqualTo test");
    }
    TextUITester tester3 = new TextUITester("3\na");

    frontend.mainMenu();

    String output3 = tester3.checkOutput();

    if(output2.startsWith("Choose a valid command")) {
    }

    else {
      Assertions.fail("Failed searchGreaterThanOrEqualTo test");
    }
  }

  /**
   * Tests the exit method to see if it functions correctly
   */
  @Test
  public void exitTest() {
    TextUITester tester1 = new TextUITester("4");
    Frontend frontend = new Frontend(new BackendPlaceholderFrontend());
    frontend.exit();

    String output1 = tester1.checkOutput();

    if(output1.startsWith("Exited program")) {
    }

    else {
      Assertions.fail("Failed exit test");
    }
  }

}
