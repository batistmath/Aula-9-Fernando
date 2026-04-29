package model;

public class Violao12Cordas extends Violao {

    public Violao12Cordas() {
        super("Violao 12 Cordas", "Aco", 12, "Acustico", "Avancado");
        caracteristicas.add("Dobro de cordas agrupadas em duplas");
        caracteristicas.add("Metade das cordas afinadas uma oitava acima");
        caracteristicas.add("Ressonancia plena e som rico");
        caracteristicas.add("Estrutura similar ao violao classico");
        caracteristicas.add("Exige tecnica para pressionar duas cordas simultaneamente");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO 12 CORDAS =====");
        imprimirDados();
    }
}
