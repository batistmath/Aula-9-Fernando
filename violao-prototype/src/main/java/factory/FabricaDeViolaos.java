package factory;

import model.*;

import java.util.HashMap;
import java.util.Map;

public class FabricaDeViolaos {

    private static FabricaDeViolaos instancia;
    private final Map<String, Violao> prototipos = new HashMap<>();

    private FabricaDeViolaos() {
        registrarPrototipos();
    }

    public static FabricaDeViolaos getInstancia() {
        if (instancia == null) {
            instancia = new FabricaDeViolaos();
        }
        return instancia;
    }

    private void registrarPrototipos() {
        prototipos.put("1", new ViolaoClassico());
        prototipos.put("2", new ViolaoFolk());
        prototipos.put("3", new ViolaoFlet());
        prototipos.put("4", new ViolaoJumbo());
        prototipos.put("5", new Violao7Cordas());
        prototipos.put("6", new Violao12Cordas());
        prototipos.put("7", new ViolaoZero());
        prototipos.put("8", new ViolaoDuploZero());
        prototipos.put("9", new ViolaoTriploZero());
    }

    public Violao clonarRaso(String opcao) {
        Violao prototipo = prototipos.get(opcao);
        if (prototipo == null) {
            throw new IllegalArgumentException("Opcao invalida: " + opcao);
        }
        return prototipo.clonarRaso();
    }

    public Violao clonarProfundo(String opcao) {
        Violao prototipo = prototipos.get(opcao);
        if (prototipo == null) {
            throw new IllegalArgumentException("Opcao invalida: " + opcao);
        }
        return prototipo.clonarProfundo();
    }

    public void exibirMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║       FABRICA DE VIOLOES - CATALOGO      ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  [1] Violao Classico                     ║");
        System.out.println("║  [2] Violao Folk                         ║");
        System.out.println("║  [3] Violao Flet                         ║");
        System.out.println("║  [4] Violao Jumbo                        ║");
        System.out.println("║  [5] Violao 7 Cordas                     ║");
        System.out.println("║  [6] Violao 12 Cordas                    ║");
        System.out.println("║  [7] Violao Zero   (Parlor)              ║");
        System.out.println("║  [8] Violao Duplo Zero   (Parlor)        ║");
        System.out.println("║  [9] Violao Triplo Zero  (Parlor)        ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
