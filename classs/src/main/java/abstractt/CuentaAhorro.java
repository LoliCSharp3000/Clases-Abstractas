package abstractt;

public class CuentaAhorro extends Cuenta{
    private double interesMensual;

    public void setInteresMensual(double interesMensual) {
        this.interesMensual = interesMensual;
    }
    public double getInteresMensual() {
        return interesMensual;
    }
    public double depositar(double cantidad){
        setSaldo(cantidad * interesMensual);
        return getSaldo();
    }
    public double retirar(double cantidad){
        setSaldo(cantidad * -1);
        return getSaldo();
    }
}
