package EmployeeCrudExample;

public class Employee {
    private String eName;
    private int eSalary;
    private String eAdd;
    private String eMail;

    public Employee() {

    }

    public Employee(String eName, int eSalary, String eAdd, String eMail) {
        this.eName = eName;
        this.eSalary = eSalary;
        this.eAdd = eAdd;
        this.eMail = eMail;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public int geteSalary() {
        return eSalary;
    }

    public void seteSalary(int eSalary) {
        this.eSalary = eSalary;
    }

    public String geteAdd() {
        return eAdd;
    }

    public void seteAdd(String eAdd) {
        this.eAdd = eAdd;
    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    @Override
    public String toString() {
        return "Employee[eName=" + eName + ", eSalary=" + eSalary + ", eAdd=" + eAdd + ", eMail=" + eMail + "]";
    }

}
