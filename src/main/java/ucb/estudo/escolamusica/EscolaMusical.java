/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class EscolaMusical {

    public static void main(String[] args) {
        System.out.println("Iniciando a Orquestra!!!");

        InstrumentoMusical[] banda = new InstrumentoMusical[5];

        banda[0] = new ViolaoExercicio("Violão Yamaha", "Madeira", 6);
        banda[1] = new TecladoExercicio("Teclado Roland", "Plástico e Metal", 61);
        banda[2] = new SaxofoneExercicio("Saxofone Selmer", "Latão", "Tenor");
        banda[3] = new FlautaExercicio("Flauta Yamaha", "Metal", "Transversal");
        banda[4] = new BateriaExercicio("Bateria Pearl", "Madeira e Metal", 7);

        apresentarBanda(banda);

        System.out.println(" A apresentação terminou com sucesso!!!");
    }

    public static void apresentarBanda(InstrumentoMusical[] banda) {
        for (InstrumentoMusical instrumento : banda) {
            System.out.println("=== " + instrumento.getNome() + " ===");
            instrumento.mostrarInformacoes();
            instrumento.afinar();
            instrumento.tocar();
            System.out.println();
        }
    }
}
