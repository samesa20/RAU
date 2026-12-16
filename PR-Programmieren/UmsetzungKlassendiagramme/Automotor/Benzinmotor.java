package Automotor;

import java.util.Vector;

public class Benzinmotor extends Motor {
    private Vector<Benzinzylinder> cylinders = new Vector<Benzinzylinder>();

    public Benzinmotor(Kolbenwelle crankshaft, int count) {
        super(crankshaft);
        for (int i = 0; i < count; i++) {
            cylinders.add(new Benzinzylinder());
        }
    }

    public int getCylinderCount() {
        return cylinders.size();
    }
}
