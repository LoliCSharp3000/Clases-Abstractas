package abstractt;

public abstract class Cuenta {
    private String titular;
    private double saldo;
    private int numeroCuenta;

    public void setTitular(String titular) {
        this.titular = titular;
    }
    public String getTitular() {
        return titular;
    }
    public void setSaldo(double saldo) {
        this.saldo += saldo;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public int getNumeroCuenta() {
        return numeroCuenta;
    }
    public abstract double depositar(double cantidad);
    public abstract double retirar(double cantidad);
    public void mostrarInfo(){
        String info = String.format("""
                Titular: %s
                Saldo: %.2f
                numero de cuenta: %d
                """, titular, saldo, numeroCuenta);
        System.out.println(info);
    }
}
