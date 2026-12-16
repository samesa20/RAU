package Automotor;

import java.util.Vector;

public class Dieselmotor extends Motor {
    private Vector<Dieselzylinder> cylinders = new Vector<Dieselzylinder>();

    public Dieselmotor(Kolbenwelle crankshaft, int count) {
        super(crankshaft);
        for (int i = 0; i < count; i++) {
            cylinders.add(new Dieselzylinder());
        }
    }

    public int getCylinderCount() {
        return cylinders.size();
    }
}