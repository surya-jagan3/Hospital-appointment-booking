public class Patient {
    private String name;
    private int age;
    private String dateOfBirth;
    private String gender;
    private String address;
    private String doctorName;
    private String slot;
    private String reason;

    public Patient(String name, int age, String dateOfBirth, String gender, 
                  String address, String doctorName, String slot, String reason) {
        this.name = name;
        this.age = age;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.doctorName = doctorName;
        this.slot = slot;
        this.reason = reason;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
    public String getDoctorName() { return doctorName; }
    public String getSlot() { return slot; }
    public String getReason() { return reason; }
}