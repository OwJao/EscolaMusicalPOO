/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class TecladoExercicio extends InstrumentoMusical {
    private int numeroTeclas;

    public TecladoExercicio(String nome_p, String material_p, int numeroTeclas_p) {
        super(nome_p, material_p);
        this.numeroTeclas = numeroTeclas_p;
    }
    
    @Override
    public void tocar() {
        System.out.println("Tocando Forró Boys no " + getNome());
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Teclas: " + getNumeroTeclas());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a afinação das " + getNumeroTeclas() + " teclas.");
    }

    public int getNumeroTeclas() {
        return numeroTeclas;
    }
}
