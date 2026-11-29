/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP_Project;

/**
 *
 * @author Qsai3
 */
public class CPU {
    private String model;
    private int numberOfCores;
    private float clockSpeed;
    private int accumulatorRegister;
    private int programCounter;
    
    public CPU(String model, int numberOfCores , float clockSpeed ){
    this.model = model;
    this.numberOfCores = numberOfCores;
    this.clockSpeed = clockSpeed;
    accumulatorRegister = 0;
    programCounter = 0;
    }
    
    public void displayCpuSpecifications(){
        System.out.println("Name: "+model);
        System.out.println("Nmber Of Cores is: "+numberOfCores);
        System.out.println("Speed of Clock is: "+clockSpeed);
        System.out.println("Accumulator Register: " + accumulatorRegister);
        System.out.println("Program Counter: " + programCounter);
    }
    public void provideControlledAccessToCpuState(){
    
    }
    public void ResetCpuRegisters(){
    
    }
}
