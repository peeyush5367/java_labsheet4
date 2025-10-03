class VariableDemo {
    static int staticVar = 100;
    int instanceVar = 50;

    public void show() {
        System.out.println("Static: " + staticVar + ", Instance: " + instanceVar);
    }

    public static void main(String[] args) {
        VariableDemo obj1 = new VariableDemo();
        VariableDemo obj2 = new VariableDemo();

        obj1.show();
        obj2.show();

        obj1.instanceVar = 200;
        VariableDemo.staticVar = 500;

        obj1.show();
        obj2.show();
    }
}
