/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class SaxofoneExercicio extends InstrumentoMusical {
    private String tipo;

    public SaxofoneExercicio(String nome_p, String material_p, String tipo_p) {
        super(nome_p, material_p);
        this.tipo = tipo_p;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando jazz no saxofone " + getTipo());
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo de Saxofone: " + getTipo());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Afinando o saxofone " + getTipo() + ".");
    }

    public String getTipo() {
        return tipo;
    }
}
