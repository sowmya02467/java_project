class Employee {

    void work() {  // method= function
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {

    void coding() {
        System.out.println("Developer is coding");
    }

    public static void main(String[] args) {

        Developer d1 = new Developer();

        d1.work();
        d1.coding();
    }
}