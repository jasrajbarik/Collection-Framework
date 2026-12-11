package com.kodewala.Set.Set.Collection3;

public class Customer {
    String firstName;
    String lastName;
    String mailId;

    public Customer(String _firstName, String _lastName, String _mailId) {
        super();
        this.firstName =_firstName;
        this.lastName = _lastName;
        this.mailId = _mailId;
    }

    @Override
    public String toString() {
        return "Customer{ " + "firstName = " + firstName + ", lastName = " + lastName + ", email = " + mailId + " }";
    }
}
