/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minicomputer;
import java.util.Scanner;
public class MiniComputer {

    /**
     * @param args the command line arguments
     */
  public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Computer pc = null;
        int choice;

        do {

            System.out.println("\n===== MiniComputer =====");
            System.out.println("1. Create Computer");
            System.out.println("2. Power ON");
            System.out.println("3. Power OFF");
            System.out.println("4. Display Specifications");
            System.out.println("5. Display Power Status");
            System.out.println("6. Display RAM");
            System.out.println("7. Allocate RAM");
            System.out.println("8. Release RAM");
            System.out.println("9. Display Storage");
            System.out.println("10. Store Data");
            System.out.println("11. Remove Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (pc == null && choice >= 2 && choice <= 11) {
                System.out.println("Create a computer first!");
                continue;
            }

            switch (choice) {

                case 1:

                    input.nextLine();

                    System.out.print("Computer Name: ");
                    String name = input.nextLine();

                    System.out.print("CPU Model: ");
                    String model = input.nextLine();

                    System.out.print("Number of Cores: ");
                    int cores = input.nextInt();

                    System.out.print("Clock Speed: ");
                    double speed = input.nextDouble();

                    System.out.print("RAM Capacity (MB): ");
                    int ramSize = input.nextInt();

                    input.nextLine();

                    System.out.print("Storage Name: ");
                    String storageName = input.nextLine();

                    System.out.print("Storage Capacity (GB): ");
                    int storageSize = input.nextInt();

                    if (cores > 0 && speed > 0 &&
                        speed <= Double.MAX_VALUE &&
                        ramSize > 0 && storageSize > 0) {

                        CPU cpu = new CPU(model, cores, speed);

                        RAM ram = new RAM(ramSize);

                        Storage storage =
                                new Storage(storageName, storageSize);

                        pc = new Computer(name, cpu, ram, storage);

                        System.out.println("Computer Created");

                    } else {
                        System.out.println("Invalid specifications");
                    }

                    break;

                case 2:
                    pc.powerOn();
                    break;

                case 3:
                    pc.shutDown();
                    break;

                case 4:
                    pc.displaySpecifications();
                    break;

                case 5:
                    pc.displayPowerStatus();
                    break;

                case 6:
                    pc.getRam().displayMemory();
                    break;

                case 7:

                    System.out.print("Enter amount: ");
                    int allocate = input.nextInt();

                    if (pc.getRam().allocateMemory(allocate))
                        System.out.println("Memory allocated");
                    else
                        System.out.println("Invalid allocation");

                    break;

                case 8:

                    System.out.print("Enter amount: ");
                    int release = input.nextInt();

                    if (pc.getRam().releaseMemory(release))
                        System.out.println("Memory released");
                    else
                        System.out.println("Invalid release");

                    break;

                case 9:
                    pc.getStorage().displaySpecifications();
                    break;

                case 10:

                    System.out.print("Enter data size: ");
                    int store = input.nextInt();

                    if (pc.getStorage().storeData(store))
                        System.out.println("Data stored");
                    else
                        System.out.println("Invalid operation");

                    break;

                case 11:

                    System.out.print("Enter data size: ");
                    int remove = input.nextInt();

                    if (pc.getStorage().removeData(remove))
                        System.out.println("Data removed");
                    else
                        System.out.println("Invalid operation");

                    break;

                case 0:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        input.close();
    }
}
    
