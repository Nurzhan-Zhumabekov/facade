package main.java.org.example;

public class ComputerFacade {
    private final CPU cpu;
    private final Memory memory;
    private final HardDrive hardDrive;
    public ComputerFacade() {
        this.cpu = new CPU();
        this.memory = new Memory();
        this.hardDrive = new HardDrive();
    }
    public void start(){
        System.out.println("Computer started");
        cpu.freeze();
        String bootData = hardDrive.read(0,1024);
        memory.load(0,bootData);
        cpu.execute();
        System.out.println("Computer started");
    }
}
