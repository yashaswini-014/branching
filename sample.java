public class sample {

    private String name;

    public sample(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        sample obj = new sample("Yashu");
        obj.display();
    }
}