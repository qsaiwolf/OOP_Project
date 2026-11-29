/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP_Project;

/**
 *
 * @author Qsai3
 */
public class Storage {
    private String model;
    private int totalCapactiy;
    private int usedCapactiy;
    
    public Storage(String model , int totalCapactiy){
        this.model = model;
        if (totalCapactiy >= 0) this.totalCapactiy = totalCapactiy;
        else System.out.println("Invalid Capacity");
        usedCapactiy = 0;
    }
    
    public void displayStorageSpecifications(){
        System.out.println("Storage: "+model);
        System.out.println("Capacity: "+totalCapactiy+"GB");
        System.out.println("Used Capacity: "+usedCapactiy);
    }
    public void reportAvailableStorageSpace(){
        
    }
    public void SimulateStoringAndRemovingData(){
        
    }
    public int getAvailableStorage(){
    return totalCapactiy-usedCapactiy;
    }
}
