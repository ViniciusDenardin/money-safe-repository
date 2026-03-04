public class euro extends moeda {
    // dolar hoje está 6,11
    private static final double COTACAO = 6.11;

    public euro(double valor) {
        super(valor);
    }

    @Override
    public double converter() {
        return this.valor * COTACAO;
    }

    @Override
    public String toString() {
        return "Euro (€): " + String.format("%.2f", valor);
    }
}