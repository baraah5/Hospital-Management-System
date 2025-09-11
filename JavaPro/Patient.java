import java.util.ArrayList;
import java.util.List;

public class Patient extends User {

    private int age ;
    private String gender ;
    public static List<Patient> patientList = new ArrayList<>(); 
    
    public Patient(int id , String name , int age , String gender ){
        super(id, name);
        this.age =age;
        this.gender = gender.toUpperCase();
    }

    public void addPatient (Patient patient){
        if(!patientList.contains(patient)){
            patientList.add(patient);
            System.out.println("Added..\n");
        }else{
            System.out.println("The patient already found\n");
        }
    }

    public void editInfo (int id , String name , int age , String gender ){

        Patient pat = searchPat(id);
        if (pat != null) {
            pat.username = name.toLowerCase();
            pat.age =age;
            pat.gender = gender.toUpperCase();
            System.out.println("Patient info updated successfully.\n");
            
        }else{
            System.out.println("Patient not found.\n");
        }
       
    }

    public void removePatient (Patient patient){
        if(patientList.contains(patient)){
            patientList.remove(patient);
            System.out.println("Removed..\n");
        }else{
            System.out.println("Patient not found\n");
        }
    }

    public Patient searchPat(int id){
        for(Patient pat : patientList){
            if(pat.getId() == id){
                return pat;
            }
        }
        return null;
    }

    public Patient searchPat(String name){
        for(Patient pat : patientList){
            if(pat.getName().equals(name)){
                return pat;
            }
        }
        return null;
    }



    public void viewPatients(){
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.\n");
            return;
        }
        for(Patient pat : patientList){
            System.out.println(pat);
        }
    }

    public void viewProfile(){
        System.out.println(this);
    }


   

    public void setAge(int age){
        this.age = age;
    }

    public void setGender(String gender){
        this.gender = gender.toUpperCase();
    }

   
    public String getName(){
        return username.toUpperCase();
    }

    public int getAge(){
        return age;
    }

    public String getGender(){
        return gender;
    }


    public String toString() {
        return "Patient ID: " + getId() + ", Name: " + getName() + ", Age: " + age + ", Gender: " + gender;
    }


}

