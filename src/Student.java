public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: student name cannot be empty");
        }
        this.name = name;
        setBagSize(bagSize); // reuses validation below instead of repeating code
    }

    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a bag must have 1-100 l");
        }
        this.bagSize = size;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
}