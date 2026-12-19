package HospitalBillSystem;
abstract class Hospital{
    int patientId;
    String patientName;
    String patientDisease;

    Hospital(int patientId,String patientName,String patientDisease){
        this.patientId=patientId;
        this.patientName=patientName;
        this.patientDisease=patientDisease;

    }
    
    public void displayPatientDetails(){
        System.out.println("Patient Id: "+patientId);
        System.out.println("Patient Name: "+patientName);
        System.out.println("Patient Disease: "+patientDisease);

    }

    abstract void totalBill();
}
