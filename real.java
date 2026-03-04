public class real extends moeda {
    public real(double valor) {
        super(valor);
    }

    @Override
    public double converter() {
        return this.valor; // 1 Real = 1 Real
    }

    @Override
    public String toString() {
        return "Real (R$): " + String.format("%.2f", valor);
    }
}