package model;

public class ViolaoJumbo extends Violao {

    public ViolaoJumbo() {
        super("Violao Jumbo", "Aco", 6, "Eletroacustico", "Intermediario");
        caracteristicas.add("Corpo mais largo e base mais arredondada");
        caracteristicas.add("Som mais grave e encorpado");
        caracteristicas.add("Ficou famoso nas maos de Elvis Presley");
        caracteristicas.add("Modelos eletroacusticos com cordas de aco");
        caracteristicas.add("Parecido com o classico, porem maior");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO JUMBO =====");
        imprimirDados();
    }
}
