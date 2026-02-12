public class Patient extends Person {

    private boolean admitted;

    public Patient(String name, int age) {
        super(name, age);
        this.admitted = true;
    }

    public void discharge() {
        admitted = false;
    }

    public boolean isAdmitted() {
        return admitted;
    }

    @Override
    public String toString() {
        return name + " (Admitted: " + admitted + ")";
    }
}
