package kasus2;

/**
 * Nama: ChristianSuwondo
 */
public class Memory {
    private String external;
    private String internal;

    public Memory(String external, String internal) {
        this.external = external;
        this.internal = internal;
    }

    public String getExternal() {
        return external;
    }

    public String getInternal() {
        return internal;
    }
}