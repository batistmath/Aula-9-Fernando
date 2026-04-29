package model;

public class ViolaoClassico extends Violao {

    public ViolaoClassico() {
        super("Violao Classico", "Nylon", 6, "Acustico", "Iniciante");
        caracteristicas.add("Modelo acustico com seis cordas de nylon");
        caracteristicas.add("Custo mais baixo comparado aos outros tipos");
        caracteristicas.add("Leve e macio, confortavel para iniciantes");
        caracteristicas.add("Facil de encontrar no mercado");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO CLASSICO =====");
        imprimirDados();
    }
}
