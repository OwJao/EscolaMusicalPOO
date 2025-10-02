/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author joao.aassuncao
 */
public abstract class InstrumentoMusical {
    protected String nome;
    protected String material;
    
    public InstrumentoMusical(String nome_p, String material_p){
        this.nome = nome_p;
        this.material = material_p;
    }
    
    public abstract void tocar();
    
    public void afinar() {
        System.out.println("Afinando o "+nome+"...");
    };
    
    public void mostrarInformacoes() {
        System.out.println("Instrumento: "+nome);
        System.out.println("Material: "+material);
    }

    public String getNome() {
        return nome;
    }

    public String getMaterial() {
        return material;
    }
}
