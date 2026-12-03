package dependency;

import kasus1.CPU;
import kasus1.Keyboard;
import kasus1.Komputer;
import kasus1.Mouse;

/**
 * Nama: ChristianSuwondo
 */
public class mainKomputer {
    public static void main(String[] args) {
        Komputer komp = new Komputer("ASUS ExpertBook Flip", "B5302FEA-LG7110T");
        komp.addKomponen(
            new CPU("intel Core i7"),
            new Keyboard("Logitec"),
            new Mouse("Wireless HP S4000 Gold")
        );
        komp.displayData();
    }
}