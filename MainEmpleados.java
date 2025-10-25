public class MainEmpleados {
    public static void main(String[] args) {
        Empleado[] empleados = new Empleado[] {
            new EmpleadoPlanta("Ana", 50000),
            new EmpleadoTemporal("Luis", 300, 120)
        };
        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " sueldo: " + e.calcularSueldo());
            if (e instanceof EmpleadoPlanta) {
                System.out.println(e.getNombre() + " es de planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println(e.getNombre() + " es temporal");
            }
        }
    }
}
