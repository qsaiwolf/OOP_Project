/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP_Project;
import java.util.Scanner;

/**
 *
 * @author Qsai3
 */
public class OOP_Project {
    Computer pc;
    Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Wclome To Computer");
        OOP_Project app = new OOP_Project();
        app.menu();
    }
    void menu(){
    int x;
    do {
        
        System.out.println("1- Build Computer. \n2- Power Status. \n3- View the computer's hardware specifications. \n4- Display available and used RAM. \n5- Allocate and release RAM. \n6- Display available storage capacity. \n\n 0- Exit");
        x = input.nextInt();
        switch(x){
            case 1:
                buildPC();
                break;
            case 2:
                if(pc.displayCurrentPowerStatus()) System.out.println("Is Running");
                else System.out.println("Is OFF");
                break;
            case 3:
                pc.displayComputerSpecifications();
                break;
            case 4:
                pc.ram.dispaly();
                break;
            case 5:
                
                break;
            case 6:
                System.out.println("The Free Storage "+pc.storage.getAvailableStorage()+"GB");
                break;
            default:
                System.out.println("Invalid choice");
            }
        }while (x != 0);
    }
    void buildPC(){
            System.out.println("Welcome To My Computer");
            System.out.println("Build Computer");
            System.out.println("Enter Name Of Computer");
            String name = input.next();
            
            System.out.println("\nCPU Specifications");
            System.out.println("1- Name Model CPU");
            String cpuName = input.next();
            System.out.println("2- The Cpu Cores");
            int cores = input.nextInt();
            System.out.println("3- Clock Speed");
            float clockCpu = input.nextFloat();
            
            System.out.println("\nRAM Specifications");
            System.out.println("The RAM Capacity In GB");
            int ram_capacity = input.nextInt();
            
            
            System.out.println("\nStorage Specifications");
            System.out.println("1- Name Model Storage");
            String name_storage = input.next();
            System.out.println("2- The Storage Capacity in GB");
            int storage_capacity = input.nextInt();
            pc = new Computer(name, new CPU(cpuName, cores, clockCpu) , new RAM(ram_capacity) , new Storage(name_storage,storage_capacity));
    }
}
