public record Point3D(double x, double y, double z) {
    public static void main(String[] args) {
        Point3D a = new Point3D(1, 2, 3);
        Point3D b = new Point3D(1, 2, 3);
        System.out.println(a);
        System.out.println("equals: " + a.equals(b));
        System.out.println("==: " + (a == b));
    }
}
