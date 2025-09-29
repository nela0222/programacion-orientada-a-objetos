public class CuentaBancaria {

    private String numCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria() {
        this.numCuenta = "";
        this.titular = "";
        this.saldo = 0.0;
    }

    public CuentaBancaria(String numCuenta, String titular, double saldo) {
        this.numCuenta = numCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numCuenta;
    }

    public void setNumeroCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito exitoso. Su saldo es de: " + saldo);
        } else {
            System.out.println("La cantidad debe ser mayor a 0.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso. Su saldo es de: " + saldo);
            } else {
                System.out.println("Fondos insuficientes. Su saldo es de: " + saldo);
            }
        } else {
            System.out.println("La cantidad debe ser mayor a 0.");
        }
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" + "Numero de cuenta='" + numCuenta + '\'' + ", Titular='" + titular + '\'' + ", Saldo=" + saldo + '}';
    }

    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("99621092", "Nela Diaz", 100000.0);

        System.out.println(cuenta1);
        cuenta1.depositar(50000.0);
        cuenta1.retirar(30000.0);
        cuenta1.retirar(200000.0);
        System.out.println(cuenta1);
    }
}
