public abstract class moeda {

    // aqui a classe moeda é abstrata, pois não faz sentido criar uma moeda genérica
    // testeeeeeee para subir branch do cofrinho em dev

    protected double valor;

    public moeda(double valor) {
        this.valor = valor;
    }

    public abstract double converter();

    @Override
    public String toString() {
        return "Valor: " + String.format("%.2f", valor);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        moeda moeda = (moeda) obj;
        return Double.compare(moeda.valor, valor) == 0;
    }
}