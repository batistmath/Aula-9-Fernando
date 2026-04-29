package model;

public class Violao7Cordas extends Violao {

    public Violao7Cordas() {
        super("Violao 7 Cordas", "Nylon", 7, "Acustico", "Avancado");
        caracteristicas.add("Conhecido como o 'violao brasileiro'");
        caracteristicas.add("Indicado para choro e samba");
        caracteristicas.add("Estrutura similar ao violao classico");
        caracteristicas.add("Setima corda afinada de forma mais grave");
        caracteristicas.add("Exige conhecimento tecnico do musico");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO 7 CORDAS =====");
        imprimirDados();
    }
}
