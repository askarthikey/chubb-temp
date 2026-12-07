package com.day1;

public class Customer {

    private int customerId;
    private String customerName;
    private int age;
    private String city;
    private String email;
    private String mobileNumber;
    private String gender;

    // Static variables
    static String companyAddress;
    static String website;
    static String companyName;

    // Static block
    static {
        companyAddress = "Hyderabad, Telangana";
        website = "chubb.com";
        companyName = "Chubb Insurance";
    }

    // Constructor with all details
    public Customer(int customerId, String customerName, int age, String city,
                    String email, String mobileNumber, String gender) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.city = city;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.gender = gender;
    }

    // Constructor with default city
    public Customer(int customerId, String customerName, int age) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.city = "Pune";
    }

    // Constructor with four parameters
    public Customer(int customerId, String customerName, int age, String city) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.city = city;
    }

    // Static method
    public static void displayCompanyDetails() {

        System.out.println("Company Address: " + companyAddress);
        System.out.println("Website: " + website);
        System.out.println("Company Name: " + companyName);
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void displayCustomerDetails() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Gender: " + gender);
    }
}