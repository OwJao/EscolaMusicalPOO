/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public class ViolaoExercicio extends InstrumentoMusical {
    private int numeroCordas;
    
    
    public ViolaoExercicio(String nome, String material, int numeroCordas_p) {
        super(nome, material);
        this.numeroCordas = numeroCordas_p;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando Stairway to Heaven no "+ getNome());
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando a tensão das "+getNumeroCordas()+" cordas.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Cordas: "+getNumeroCordas());
    }

    public int getNumeroCordas() {
        return numeroCordas;
    }
    
}
