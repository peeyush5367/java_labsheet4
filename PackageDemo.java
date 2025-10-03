class PackageHelper {
    int defaultValue = 10;  // default access
}

public class PackageDemo {
    public static void main(String[] args) {
        PackageHelper obj = new PackageHelper();
        System.out.println("Default value: " + obj.defaultValue);
    }
}
