package main.java.org.example;

public class HardDrive {
    public String read(long lba, int size){
        System.out.println("HardDrive : reading data");
        return "OS Boot Sector";
    }

    public static class Main {
        public static void main(String[] args) {
            ComputerFacade computer = new ComputerFacade();
            computer.start();
        }
    }
}
