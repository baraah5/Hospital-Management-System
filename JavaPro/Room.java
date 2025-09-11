
public class Room {
    
    private int id ;
    private boolean available;
    private Department department;
    private Patient currentPatient;

    public Room(int id){
        this.id = id;
        this.available = true;
    }

    public void use(Patient patient){
        if(this.available){
            this.available = false;
            this.currentPatient = patient;
            System.out.println("Room " + id + " is use by " + patient.getName() + "\n");
        }else{
            System.out.println("Room " + id + "isn't available \n");
        }
    }

    public void releaseRoom(){
        if(!this.available){
            this.available = true;
            this.currentPatient = null;
            System.out.println("Room " + id + " is available now\n");
        }else{
            System.out.println("The already available \n");
        }
    }

    public void assignDepartment(Department department){
        this.department = department;

    }

    public Department getDepartment() {
        return department;
    }

    public void assignPatient(Patient patient){
        this.currentPatient = patient;

    }

    public Patient getCurrentPatient() {
        return currentPatient;
    }

    public boolean isAvailable() {
        return available;
    }


    public void setId(int id){
        this.id = id;
    }
    
    public int getId(){
        return id;
    }

    public String viewRoomInfo() {
        return "Room ID: " + id + ", Available: " + available + ", Department: " + (department != null ? department.getName() : "None") + ", Current Patient: " + (currentPatient != null ? currentPatient.getName() : "None");
    }

    
}
