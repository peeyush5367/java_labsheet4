class StaticBlock {
    static int x;
    static {
        x = 10;
        System.out.println("Static block executed. x = " + x);
    }
}

public class StaticBlockDemo {
    public static void main(String[] args) {
        System.out.println("Main started");
        StaticBlock obj = new StaticBlock();
        System.out.println("Static variable x = " + StaticBlock.x);
    }
}
