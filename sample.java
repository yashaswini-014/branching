public class Sample {

    private String name;

    public Sample(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        Sample obj = new Sample("Yashu");
        obj.display();
    }
}