/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacoches;
import java.util.ArrayList;

/**
 *
 * @author alvar
 */
public class Circuito {
    private ArrayList<Float> rectas = new ArrayList<>();
    private ArrayList<Float> curvas = new ArrayList<>();
    
    public Circuito(ArrayList<Float> rectas, ArrayList<Float> curvas){
        this.rectas = rectas;
        this.rectas = curvas;
    }
    
    public void setRectas(ArrayList<Float> rectas){
        this.rectas = rectas;
    }
    
    public void setCurvas(ArrayList<Float> curvas){
        this.curvas = curvas;
    }
    
    public Float[] getRectas(){
        return this.rectas.toArray(new Float[0]);
    }
    
    public Float[] getCurvas(){
        return this.curvas.toArray(new Float[0]);
    }
}
