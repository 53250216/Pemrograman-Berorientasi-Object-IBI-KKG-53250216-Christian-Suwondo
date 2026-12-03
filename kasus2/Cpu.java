package kasus2;

/**
 * Nama: ChristianSuwondo
 */
public class Cpu {
    private String cpu_Name;
    private String cpu_Speed;
    private String cpu_Type;

    public Cpu(String cpu_Name, String cpu_Speed, String cpu_Type) {
        this.cpu_Name = cpu_Name;
        this.cpu_Speed = cpu_Speed;
        this.cpu_Type = cpu_Type;
    }

    public String getCpu_Name() {
        return cpu_Name;
    }

    public String getCpu_Speed() {
        return cpu_Speed;
    }

    public String getCpu_Type() {
        return cpu_Type;
    }
}