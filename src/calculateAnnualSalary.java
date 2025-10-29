public double calculateAnnualSalary() {
    double annualSalary = salary * 12;
    double tax = annualSalary * 0.1; // 10% pajak
    return annualSalary - tax;
}
