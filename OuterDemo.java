class Outer {
    static class Inner {
        void greet() { System.out.println("Hello from Inner class!"); }
    }
}

public class OuterDemo {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner();
        obj.greet();
    }
}
