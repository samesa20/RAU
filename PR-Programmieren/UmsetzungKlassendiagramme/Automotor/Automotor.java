package Automotor;

public class Automotor {
	public static void main(String[] args) {
        Kolbenwelle crankShaft1 = new Kolbenwelle();
        Kolbenwelle crankShaft2 = new Kolbenwelle();
        Kolbenwelle crankShaft3 = new Kolbenwelle();

        Benzinmotor gasoline1 = new Benzinmotor(crankShaft1, 12);
        Benzinmotor gasoline2 = new Benzinmotor(crankShaft2, 4);
        Dieselmotor diesel1 = new Dieselmotor(crankShaft3, 4);

        System.out.println("Benzinmotor 1: " + gasoline1.getCylinderCount() + " Zylinder, Kolbenwelle: " + gasoline1.getCrankshaft());
        System.out.println("Benzinmotor 2: " + gasoline2.getCylinderCount() + " Zylinder, Kolbenwelle: " + gasoline2.getCrankshaft());
        System.out.println("Dieselmotor 1: " + diesel1.getCylinderCount() + " Zylinder, Kolbenwelle: " + diesel1.getCrankshaft());
    }
}
