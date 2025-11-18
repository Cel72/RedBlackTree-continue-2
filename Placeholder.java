import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Placeholder implements IterableMultiKeySortedCollectionInterface<CarEntry> {

    private final List<CarEntry> carEntries;

    // Constructor initializes the carEntries list.
    public Placeholder() {
        this.carEntries = new ArrayList<>();
    }
    // Inserts CarEntry key into the list
    @Override
    public boolean insertSingleKey(CarEntry key) {
        // Simply add the car entry to the list.
        return carEntries.add(key);
    }
    //return the number of values in the tree.
    @Override
    public int numKeys() {
        return carEntries.size();
    }
    // Returns an iterator that does an in-order iteration over the list
    @Override
    public Iterator<CarEntry> iterator() {
        // Return an iterator over the list of car entries.
        return carEntries.iterator();
    }
    // Sets the starting point for iterations.
    @Override
    public void setIterationStartPoint(Comparable<CarEntry> startPoint) {
    }

    // Return size of the Car list
    @Override
    public int size() {
        return carEntries.size();
    }

    // Check if the list is empty.
    @Override
    public boolean isEmpty() {
        return carEntries.isEmpty();
    }
    // Remove all car entries
    @Override
    public void clear() {
        carEntries.clear();
    }

    @Override
    public boolean insert(KeyListInterface<CarEntry> data) throws NullPointerException, IllegalArgumentException {
        return false;
    }

    @Override
    public boolean contains(Comparable<KeyListInterface<CarEntry>> data) {
        return false;
    }
}
