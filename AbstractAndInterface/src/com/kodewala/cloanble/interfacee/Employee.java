package com.kodewala.cloanble.interfacee;

class Employee {
    int salary;

    Employee(int salary) {
        this.salary = salary;
    }

    public Employee clone() {
        return new Employee(this.salary); 
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(50000);
        Employee e2 = e1.clone();

        System.out.println(e1.salary);
        System.out.println(e2.salary);

      
    }
}