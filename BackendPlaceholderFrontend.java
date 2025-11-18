import java.io.FileNotFoundException;
import java.util.ArrayList;

public class BackendPlaceholderFrontend implements BackendInterface {
  @Override
  public void ReadCsv(String csvPath) throws FileNotFoundException {

  }

  @Override
  public ArrayList<CarEntry> ListMinimumMilage() {
    ArrayList<CarEntry> list = new ArrayList<CarEntry>();

    return list;
  }

  @Override
  public ArrayList<CarEntry> ListAboveThreshold(Integer Bound) {
    ArrayList<CarEntry> list = new ArrayList<CarEntry>();

    return list;
  }

  @Override
  public void insertNewCar(CarEntry Car) {

  }
}
////////
