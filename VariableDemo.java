
public class VariableDemo {

    int instanceVariable = 10;

    void display() {

        int localVariable = 20;

        System.out.println("Instance Variable = - VariableDemo.java:10" + instanceVariable);
        System.out.println("Local Variable = - VariableDemo.java:11" + localVariable);
    }

    public static void main(String[] args) {

        VariableDemo obj = new VariableDemo();

        obj.display();
    }
}
