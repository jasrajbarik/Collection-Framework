package com.kodewala.ToString;

public class Student {
    String name;
    int rollNo;
    String stream;

    public Student(String _name, int _rollNo, String _stream) {
        super();
        this.name = _name;
        this.rollNo = _rollNo;
        this.stream = _stream;
    }
    @Override
    public String toString() {
        return "Student [Name=" + name + ", Roll No=" + rollNo + ", Stream=" + stream + "]";
    }
}