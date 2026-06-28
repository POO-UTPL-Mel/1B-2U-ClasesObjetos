class Factura {
    private String numeroFactura;
    private double subtotal;
    private double porcentajeIVA;
    private double porcentajeDescuento;
    private double totalFinal;

    public Factura(String numeroFactura, double subtotal,
            double porcentajeIVA, double porcentajeDescuento) {
        this.numeroFactura = numeroFactura;
        this.subtotal = subtotal;
        this.porcentajeIVA = porcentajeIVA;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public void calcularTotalFinal() {
        double montoIVA = subtotal * (porcentajeIVA / 100);
        double montoDescuento = subtotal * (porcentajeDescuento / 100);
        totalFinal = subtotal + montoIVA - montoDescuento;
    }

    public double obtenerTotalFinal() {
        return totalFinal;
    }

    public String obtenerResumen() {
        return "Factura " + numeroFactura + " | Total: " + totalFinal;
    }
}

public class AppFactura {
    public static void main(String[] args) {
        Factura factura = new Factura("F-001", 100.00, 15.00, 5.00);
        factura.calcularTotalFinal();
        System.out.println(factura.obtenerResumen());
    }
}

/**
Salida esperada del RUN:
Factura F-001 | Total: 110.0
*/
