package project;




public class Medicine implements Printable {
    private String name;
    private String dosage;
    private String duration;
    private String timing;       
    private String instruction; 
    private int frequency;

    public Medicine(String name, String dosage, String duration, String timing, String instruction,int frequency) {
        this.name = name;
        this.dosage = dosage;
        this.duration = duration;
        this.timing = timing;
        this.instruction = instruction;
        this.frequency= frequency;
    }

    public String getName() {
        return name;
    }

    public void setTiming(String timing) {
        this.timing = timing;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }
    
    public String getDosage() {
        return dosage;
    }

    public String getDuration() {
        return duration;
    }

    public String getTiming() {
        return timing;
    }

    public String getInstruction() {
        return instruction;
    }
    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }
    
    
    
    
    
    
    
    

    @Override
    public void printDetails() {
        System.out.println("-----------------------------------------------");
        System.out.println("Name       : " + name);
        System.out.println("Dosage     : " + dosage);
        System.out.println("Duration   : " + duration);
        System.out.println("Timing     : " + timing);
        System.out.println("Instruction: " + instruction);
        System.out.println("Frequency  : " + frequency + " times/day");
    }

    @Override
    public String toString() {
    	return name + " (" + dosage + ", " + duration + ", " + timing + ", " + frequency + "x/day)";
    }

}


