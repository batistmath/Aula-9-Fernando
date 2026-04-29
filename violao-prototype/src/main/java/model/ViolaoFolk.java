package model;

public class ViolaoFolk extends Violao {

    public ViolaoFolk() {
        super("Violao Folk", "Aco", 6, "Eletrico/Eletroacustico", "Intermediario");
        caracteristicas.add("Corpo maior e mais 'acinturado'");
        caracteristicas.add("Cordas de aco gerando som mais encorpado");
        caracteristicas.add("Pode ser eletrico ou eletroacustico");
        caracteristicas.add("Indicado para generos pop e rock");
        caracteristicas.add("Timbre diferenciado e marcante");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO FOLK =====");
        imprimirDados();
    }
}
