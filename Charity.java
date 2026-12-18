public class Charity {
    private String name;
    private double goal;

    public Charity(String name, double goal) {
        this.name = name;
        this.goal = goal;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getGoal() { return goal; }
    public void setGoal(double goal) { this.goal = goal; }

    public void printInfo() {
        System.out.println("Charity: " + name + ", goal: $" + goal);
    }
}