package com.kodewala.Set.Set.Treeify;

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
    public boolean equals(Object obj) {
        Customer c = (Customer) obj;
        return c.firstName.equals(this.firstName) & c.lastName.equals(this.lastName) & c.mailId.equals(this.mailId);
    }

    @Override
    public int hashCode(){
        return 15256643; //here, we are achieving hash collision to understand treeify
    }
}
