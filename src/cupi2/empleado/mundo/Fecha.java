package cupi2.empleado.mundo;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int pDia, int pMes, int pAnio) {
        this.dia = pDia;
        this.mes = pMes;
        this.anio = pAnio;
    }

    public int darDia() { return dia; }
    public int darMes() { return mes; }
    public int darAnio() { return anio; }

    public int darDiferenciaEnMeses(Fecha pFecha) {
        int meses = (pFecha.darAnio() - this.anio) * 12;
        meses += (pFecha.darMes() - this.mes);
        return meses;
    }
    
    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
