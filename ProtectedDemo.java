class Parent {
    protected String message = "Hello from Parent!";
    protected void showMessage() { System.out.println(message); }
}

class Child extends Parent {
    public void display() { showMessage(); }
}

public class ProtectedDemo {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
