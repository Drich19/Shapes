public abstract class Shape {
    // name is fixed once set
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }
}