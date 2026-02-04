/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacoches;

/**
 *
 * @author alvar
 */
public class Resultado {
    private Coche c1, c2;
    private float t1, t2;
    
    public Resultado(){}
    
    public Coche getCoche1(){return this.c1;}
    public Coche getCoche2(){return this.c2;}
    public float getTiempo1(){return this.t1;}
    public float getTiempo2(){return this.t2;}
    
    public void setCoche1(Coche c){this.c1 = c;}
    public void setCoche2(Coche c){this.c2 = c;}
    public void setTiempo1(float t){this.t1 = t;}
    public void setTiempo2(float t){this.t2 = t;}
    
    public String ganador(){
        String str = "El ganador es ";
        if(t1 < t2){
            str += c1.getNombre() + " con un tiempo de " + t1 + "s sobre " + t2 + "s.";
        } else if(t1 > t2){
            str += c2.getNombre()+ " con un tiempo de " + t2 + "s sobre " + t1 + "s.";
        } else{
            str = "Los coches han empatado a " + t1 + "s.";
        }
        return str;
    }
}
