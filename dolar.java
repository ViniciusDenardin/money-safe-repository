public class dolar extends moeda {
    // dolar hoje está 5,28
    private static final double COTACAO = 5.28;

    public dolar(double valor) {
        super(valor);
    }

    @Override
    public double converter() {
        return this.valor * COTACAO;
    }

    @Override
    public String toString() {
        return "Dólar (U$): " + String.format("%.2f", valor);
    }
}