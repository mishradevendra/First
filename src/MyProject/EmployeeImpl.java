package MyProject;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

 class Employee {
    int id;
    String firstName;
    String lastName;
    int age;
    String gender;
    String departmentName;
    int joiningYear;
    String city;

    public Employee(int id, String firstName, String lastName, int age, String gender, String departmentName, int joiningYear, String city) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.departmentName = departmentName;
        this.joiningYear = joiningYear;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public int getJoiningYear() {
        return joiningYear;
    }

    public void setJoiningYear(int joiningYear) {
        this.joiningYear = joiningYear;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", departmentName='" + departmentName + '\'' +
                ", joiningYear=" + joiningYear +
                ", city='" + city + '\'' +
                '}';
    }
}
public class EmployeeImpl{
    public static void main(String[] args) {
        List<Employee>
                studentList = Arrays.asList(
                new Employee(1, "Rohit", "Mall", 30, "Male", "Mechanical Engineering", 2015, "Mumbai"),
                new Employee(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi"),
                new Employee(3, "Ankit", "Patil", 25, "Female", "Mechanical Engineering", 2019, "Kerala"),
                new Employee(4, "Satish Ray", "Malaghan", 30, "Male", "Mechanical Engineering", 2014, "Kerala"),
                new Employee(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai"),
                new Employee(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka"),
                new Employee(7, "Arun", "Vittal", 26, "Male", "Electronics Engineering", 2014, "Karnataka"),
                new Employee(8, "Nam", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka"),
                new Employee(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Karnataka"),
                new Employee(10, "Shubham", "Pandey", 26, "Male", "Instrumentation Engineering", 2017, "Mumbai"));

        List<Employee> employeeList = studentList.stream().filter(employee -> employee.getGender()
                .equals("Male")&& employee.getAge() >= 26 )
                .collect(Collectors.toList());

        System.out.println(employeeList);

    }

}
