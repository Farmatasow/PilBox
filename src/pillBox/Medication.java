package pillBox;

/**
 * Medication is the classe that determinate a mzdication to take
 */
public class Medication {
    private String name; //the name of the medication
    private String PrescribedDose ; //the Posologie of the medication
    
    public Medication(String name,String PrescribedDose) {
        this.name = name;
        this.PrescribedDose=PrescribedDose ;
    }

    public String getName() {
        return this.name;
    }
    public String getPrescribedDose(){
        return this.PrescribedDose ;
    }

}
