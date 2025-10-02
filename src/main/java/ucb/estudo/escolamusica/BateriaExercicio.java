/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class BateriaExercicio extends InstrumentoMusical {
    private int numeroPecas;

    public BateriaExercicio(String nome_p, String material_p, int numeroPecas_p) {
        super(nome_p, material_p);
        this.numeroPecas = numeroPecas_p;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando um solo de bateria no " + getNome());
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Peças: " + getNumeroPecas());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a afinação das " + getNumeroPecas() + " peças.");
    }

    public int getNumeroPecas() {
        return numeroPecas;
    }
}
