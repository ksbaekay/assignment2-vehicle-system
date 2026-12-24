public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        // protect from null values
        this.name = (name != null) ? name : "Unknown";
        this.licenseNumber = (licenseNumber != null) ? licenseNumber : "Unknown";
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }

    boolean hasLicense() {
        return !licenseNumber.equals("Unknown");
    }
}