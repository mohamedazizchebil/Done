package entities;

import java.util.Objects;

import java.sql.Date;

public class Employee {
    private Integer employeeId;
    private String firstName;
    private String lastName;
    private String position;
    private String phoneNum;
    private String email;
    private String image;
    private String gender;
    private String username;
    private String password;
    private Float salary;


    public Employee(Integer employeeId, String firstName, String lastName, String position, String phoneNum, String email,String image) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.phoneNum = phoneNum;
        this.email = email;
        this.image=image;
    }
    public Employee(Integer employeeId,String firstName, String lastName, String position, String phoneNum, String email,String image,String gender,Float salary, String username, String password) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.phoneNum = phoneNum;
        this.email = email;
        this.image=image;
        this.gender = gender;
        this.salary = salary;
        this.username = username;
        this.password=password;
    }


    public Integer getEmployeeId() {
        return employeeId;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public String getImage(){
        return image;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public String getUsername() {
        return username;
    }

    public Float getSalary() {
        return salary;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeId, employee.employeeId) && Objects.equals(firstName, employee.firstName) && Objects.equals(lastName, employee.lastName) && Objects.equals(position, employee.position) && Objects.equals(phoneNum, employee.phoneNum) && Objects.equals(email, employee.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, firstName, lastName, position, phoneNum, email);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", position='" + position + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

