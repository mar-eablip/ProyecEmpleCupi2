package cupi2.empleado.mundo;

public class Empleado {
    private String nombre;
    private String apellido;
    private int genero; // 0: Femenino, 1: Masculino
    private Fecha fechaNacimiento;
    private Fecha fechaIngreso;
    private double salario;
    private String imagen;

    public Empleado() {
        this.nombre = "Sin nombre";
        this.apellido = "Sin apellido";
        this.genero = 0;
        this.fechaNacimiento = new Fecha(1, 1, 2000);
        this.fechaIngreso = new Fecha(1, 1, 2024);
        this.salario = 0.0;
        this.imagen = "";
    }

    public String darNombre() { return nombre; }
    public String darApellido() { return apellido; }
    public int darGenero() { return genero; }
    public Fecha darFechaNacimiento() { return fechaNacimiento; }
    public Fecha darFechaIngreso() { return fechaIngreso; }
    public double darSalario() { return salario; }
    public String darImagen() { return imagen; }

    public void cambiarSalario(double pSalario) {
        this.salario = pSalario;
    }

    public void cambiarEmpleado(String pNombre, String pApellido, int pGenero, Fecha pFechaNacimiento, Fecha pFechaIngreso, double pSalario, String pImagen) {
        this.nombre = pNombre;
        this.apellido = pApellido;
        this.genero = pGenero;
        this.fechaNacimiento = pFechaNacimiento;
        this.fechaIngreso = pFechaIngreso;
        this.salario = pSalario;
        this.imagen = pImagen;
    }

    public int calcularEdad() {
        java.util.Calendar hoy = java.util.Calendar.getInstance();
        Fecha fechaHoy = new Fecha(hoy.get(java.util.Calendar.DAY_OF_MONTH), hoy.get(java.util.Calendar.MONTH) + 1, hoy.get(java.util.Calendar.YEAR));
        return fechaNacimiento.darDiferenciaEnMeses(fechaHoy) / 12;
    }

    public int calcularAntiguedad() {
        java.util.Calendar hoy = java.util.Calendar.getInstance();
        Fecha fechaHoy = new Fecha(hoy.get(java.util.Calendar.DAY_OF_MONTH), hoy.get(java.util.Calendar.MONTH) + 1, hoy.get(java.util.Calendar.YEAR));
        return fechaIngreso.darDiferenciaEnMeses(fechaHoy) / 12;
    }

    public double calcularPrestaciones() {
        return (calcularAntiguedad() * salario) / 12;
    }
}
