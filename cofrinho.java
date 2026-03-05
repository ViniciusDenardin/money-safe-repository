import java.util.ArrayList;
import java.util.List;

//teste de PULL minha xenteeeeeee
public class cofrinho {
    private List<moeda> listaMoedas;

    public cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }

    public void adicionar(moeda moeda) {
        this.listaMoedas.add(moeda);
    }

    // aqui fiz um método para remover pelo índice, retornando se foi bem-sucedido
    public boolean removerPorIndice(int index) {
        if (index >= 0 && index < listaMoedas.size()) {
            listaMoedas.remove(index);
            return true;
        }
        return false;
    }

    // aqui eu listo todas as moedas com um índice que começa em 1
    public void listarMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        System.out.println("\n--- Moedas no Cofrinho ---");
        for (int i = 0; i < listaMoedas.size(); i++) {
            // exibo (índice real + 1) e o resultado polimórfico de toString()
            System.out.println((i + 1) + " - " + listaMoedas.get(i).toString());
        }
        System.out.println("--------------------------");
    }

    // aqui o polimorfismo calcula o total chamando o converter() de cada subclasse
    public double calcularTotalConvertido() {
        if (listaMoedas.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (moeda moeda : listaMoedas) {
            total += moeda.converter();
        }
        return total;
    }

    public boolean estaVazio() {
        return listaMoedas.isEmpty();
    }
}
