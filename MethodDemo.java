class MethodDemo {
    static void staticMethod() { System.out.println("Static method called"); }
    void nonStaticMethod() {
        System.out.println("Non-static method called");
        staticMethod();
    }

    public static void main(String[] args) {
        staticMethod(); // static call
        MethodDemo obj = new MethodDemo();
        obj.nonStaticMethod();
    }
}
