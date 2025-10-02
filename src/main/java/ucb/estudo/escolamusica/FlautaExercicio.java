/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class FlautaExercicio extends InstrumentoMusical {
    private String tipo;

    public FlautaExercicio(String nome_p, String material_p, String tipo_p) {
        super(nome_p, material_p);
        this.tipo = tipo_p;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando uma melodia suave na " + getNome());
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo de Flauta: " + getTipo());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Afinando a flauta do tipo " + getTipo() + ".");
    }

    public String getTipo() {
        return tipo;
    }
}
