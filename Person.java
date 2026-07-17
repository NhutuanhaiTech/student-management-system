


public class Person {

    private static int nextId = 1;
    private String name;
    private String dob;
    private String address;
    private double height;
    private double weight;
    private int id;
    //ten
    public static final int MIN_LENGTH_NAME = 0;
    public static final int MAX_LENGTH_NAME = 100;
    //dia chi
    public static final int MIN_LENGTH_ADDRESS = 0;
    public static final int MAX_LENGTH_ADDRESS = 300;
    //chieu cao
    public static final double MIN_HEIGHT = 50.0;
    public static final double MAX_HEIGHT = 350.0;
    //can nang
    public static final double MIN_WEIGHT = 5.0;
    public static final double MAX_WEIGHT = 1000.0;

    public Person(String name, String dob, String address, double height, double weight) {
        this.name = name;
        this.dob = dob;
        this.address = address;
        this.height = height;
        this.weight = weight;
        this.id = nextId++;
    }

    public static void setNextId(int nextId) {
        Person.nextId = nextId;
    }

    public Person(int id, String name, String dob, String address, double height, double weight) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.address = address;
        this.height = height;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format(
                "%-1d  | %-12s| %-10s | %-10s | %-5.1f | %-5.1f",
                id, name, dob, address, height, weight
        );
    }

}
