public class Microcredito_v2 {
    private double monto;
    private double tasaMensual;
    private int meses;
    public Microcredito_v2(double monto, double tasaMensual, int meses) {
        this.monto = monto;
        this.tasaMensual = tasaMensual;
        this.meses = meses;
    }
    public double calcularCuotaMensual() {
        double interes = monto * tasaMensual / 100;
        return (monto / meses) + interes;
    }
}
