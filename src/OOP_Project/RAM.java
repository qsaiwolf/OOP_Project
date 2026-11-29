/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP_Project;

/**
 *
 * @author Qsai3
 */
public class RAM {
    private int totalCapacity;
    private int usedMemory;
    
    public RAM(int totalCapacity){
        if (totalCapacity >= 0) this.totalCapacity = totalCapacity;
        else System.out.println("Invalid Capacity");
        usedMemory = 0;
    }
    
    public void dispaly(){
        System.out.println("The Capacity is: "+totalCapacity+"GB");
        System.out.println("Used: "+usedMemory+"GB");
        int freeMemory = totalCapacity - usedMemory;
        System.out.println("Free: "+freeMemory+"GB");
    }
    public void allocateSpecifiedAmountOfMemory(){
    
    }
    public void releaseAllocatedMemory(){
    
    }
    public void preventInvalidMemoryOperations(){
    
    }
}
