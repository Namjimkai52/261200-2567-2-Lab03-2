public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;

    private String bloodGroup;
    private String phoneNumber;
    Patient(int id, String name, int birthYear, double height, double weight,String bloodGroup,String phoneNumber) {
        this.id = id;
        this.name = name;

        if (id < 0) {
            id = 0;
        }
        if (birthYear > 0 && birthYear <= 2024) {
            this.birthYear = birthYear;
        }else{
            this.birthYear = 1901;
        }
        if (weight >= 0 && height >= 0 ) {
            this.height = height;
            this.weight = weight;
        }else{
            this.height = 0.0;
            this.weight = 0.0;
        }
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }
    public int getid(){
        return this.id;
    }
    public String getname(){
        return this.name;
    }
    public int getBirthYear(){
        return this.birthYear;
    }
    public double getiw(){
        return this.weight;
    }
    public double geth(){
        return this.height;
    }
    public String getBloodGroup(){
        return  this.bloodGroup;
    }
    public String getPhoneNumber(){
        return this.phoneNumber;
    }
    public int getAge(int currentYear) {
        if (currentYear < 0) {
            return  currentYear + 2026;
        }else{
            return currentYear - this.birthYear;
        }
    }
    public double getBMI(double bMI){
        if (this.height <= 0 || this.weight <= 0) {
            return 0.0;
        }
        return this.weight / (this.height * this.height);

    }
    public void displayDetails ( int currentYear){
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
    }
}