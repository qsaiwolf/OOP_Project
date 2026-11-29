package OOP_Project;
/**
 *
 * @author Qsai3
 */
public class Computer {

    CPU cpu;
    RAM ram;
    Storage storage;
 
    private String name;
    private boolean powerStatus;
    
    public Computer(String name, CPU cpu, RAM ram, Storage storage){
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        powerStatus = false;
    }
    
    void powerOnTheComputer() {
        powerStatus = true;
    }
    void shutDownTheComputer() {
        powerStatus = false;
    }
    void displayComputerSpecifications (){
        System.out.println("Computer Name: "+ name);
        System.out.println("CPU Specifications\n");
        cpu.displayCpuSpecifications();
        System.out.println("\n RAM Specifications");
        ram.dispaly();
        System.out.println("\n Storage Specifications \n");
        storage.displayStorageSpecifications();
    }
    boolean displayCurrentPowerStatus(){
        return powerStatus;
    }
    
}
