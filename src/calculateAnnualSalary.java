public class Employee {
    private String name;
    private double salary;
    private String position;

    private static final double BONUS_RATE = 0.2;
    private static final double TAX_RATE = 0.1; // Tambahan fitur: pajak 10%

    public Employee(String name, double salary, String position) {
        this.name = name;
        this.salary = salary;
        this.position = position;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }
    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    // Hitung bonus
    private double calculateBonus(double rate) {
        return salary * rate;
    }

    // Hitung pajak
    private double calculateTax(double rate) {
        return salary * rate;
    }

    public void giveBonus() {
        salary += calculateBonus(BONUS_RATE);
    }

    public void promote(String newPosition, double raise) {
        position = newPosition;
        salary += raise;
    }

    // Fitur baru: menampilkan gaji tahunan setelah pajak
    public double calculateAnnualSalary() {
        double annual = (salary - calculateTax(TAX_RATE)) * 12;
        return annual;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Position: " + position);
        System.out.println("Salary: " + salary);
        System.out.println("Annual Salary (after tax): " + calculateAnnualSalary());
    }
}
