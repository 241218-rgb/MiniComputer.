/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class Computer {
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void powerOn() {

        if (poweredOn == false) {
            poweredOn = true;
            cpu.resetRegisters();
            System.out.println("Computer is ON");
        } else {
            System.out.println("Computer is already ON");
        }
    }

    public void shutDown() {

        if (poweredOn == true) {
            poweredOn = false;
            System.out.println("Computer is OFF");
        } else {
            System.out.println("Computer is already OFF");
        }
    }
    
    
     public void displayPowerStatus() {

        if (poweredOn == true)
            System.out.println("Power Status: ON");
        else
            System.out.println("Power Status: OFF");
    }
     
    public void displaySpecifications() {

        System.out.println("Computer Name: " + name);

        cpu.displaySpecifications();
        ram.displayMemory();
        storage.displaySpecifications();
        displayPowerStatus();
    }

    Object getRAM() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
