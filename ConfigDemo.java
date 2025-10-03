class Config {
    private static int maxUsers = 100;
    public static int getMaxUsers() { return maxUsers; }
    public static void setMaxUsers(int value) { if (value > 0) maxUsers = value; }
}

public class ConfigDemo {
    public static void main(String[] args) {
        System.out.println("Default Max Users: " + Config.getMaxUsers());
        Config.setMaxUsers(200);
        System.out.println("Updated Max Users: " + Config.getMaxUsers());
    }
}
