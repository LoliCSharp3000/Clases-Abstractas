package abstractt;

public class CuentaCorriente extends Cuenta {
    private double limite;
    public void setLimite(double limite) {
        this.limite = limite;
    }
    public double getLimite() {
        return limite;
    }
    public double depositar(double cantidad){
        if(cantidad < limite){
            setSaldo(cantidad);
        }else System.out.println("Has pasado el limite");
        return getSaldo();
    }
    public double retirar(double cantidad){
        if(cantidad < limite){
            setSaldo(cantidad * -1);
        }else System.out.println("Has pasado el limite");
        return getSaldo();
    }
}
