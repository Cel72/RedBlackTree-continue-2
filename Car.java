public class Car implements CarEntry {
    private String brand;
    private String model;
    private int year;
    private int price;
    private int mileage;

    public Car(String brand, String model, int year, int price, int mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.mileage = mileage;
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public Integer getYear() {
        return year;
    }

    @Override
    public Integer getPrice() {
        return price;
    }

    @Override
    public Integer getMileage() {
        return mileage;
    }

    @Override
    public int compareTo(CarEntry other) {
        return this.mileage - other.getMileage();
    }
    @Override
    public String toString() {
            return "Brand: " + brand + ", Mileage: " + mileage;
    }

}
