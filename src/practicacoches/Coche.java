/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacoches;

/**
 *
 * @author alvar
 */
public class Coche {
    private float v_recta, v_curva;
    private String nombre;
    
    //CONSTRUCTORES
    public Coche(String nombre){
        if(nombre == null){
            this.nombre = "";
        } else{
            this.nombre = nombre;
        }
    }
    
    public Coche(String nombre, float v_recta){
        if(nombre == null){
            this.nombre = "";
        } else{
            this.nombre = nombre;
            this.v_recta = v_recta;
        }
    }
    
    public Coche(String nombre, float v_recta, float v_curva){
        if(nombre == null){
            this.nombre = "";
        } else{
            this.nombre = nombre;
            this.v_recta = v_recta;
            this.v_curva = v_curva;
        }
    }
    
    public Coche(String nombre, Coche coche){
        this.nombre = nombre;
        this.v_recta = coche.v_recta;
        this.v_curva = coche.v_curva;
    }
    
    //GETTERS & SETTERS
    public String getNombre(){return this.nombre;}
    public float getVRecta(){return this.v_recta;}
    public float getVCurva(){return this.v_curva;}
    
    public void setVRecta(float v){this.v_recta = v;}
    public void setVCurva(float v){this.v_curva = v;}
    
    //METODOS DE ACELERAR Y FRENAR
    public void acelerarRecta(){this.v_recta += 5;}
    public void frenarRecta(){this.v_recta -= 5;}
    public void acelerarCurva(){this.v_curva += 5;}
    public void frenarCurva(){this.v_curva -= 5;}
    
    public void mejorar(){
        this.v_recta += 15;
        this.v_curva +=15;
    }
    
    //CALCULAR TIEMPOS
    public float tiempoRecta(float recta){
        if(this.v_recta == 0){
            return -1;
        } else{
            return (recta/this.v_recta)*3600;
        }
    }
    
    public float tiempoCurva(float curva){
        if(this.v_curva == 0){
            return -1;
        } else{
            return (curva/this.v_curva)*3600;
        }
    }
    
    public boolean estaDetenido(){
        return this.v_recta == 0 || this.v_curva == 0;
    }
    
    public float tiempoCircuito(Circuito circuito){
        float t = 0;
        
        Float[] rectas = circuito.getRectas();
        Float[] curvas = circuito.getCurvas();
        
        for(Float r : rectas){
            t += this.tiempoRecta(r);
        }
        
        for(Float c : curvas){
            t += this.tiempoCurva(c);
        }
        
        return t;
    }
    
    public Resultado competir(Coche coche, Circuito circuito, int vueltas){
        Resultado r = new Resultado();
        float t1 = 0, t2 = 0;
        
        r.setCoche1(this);
        r.setCoche2(coche);
        
        for(int i = 0; i < vueltas; i++){
            t1 += this.tiempoCircuito(circuito);
            t2 += coche.tiempoCircuito(circuito);
        }
        
        r.setTiempo1(t1);
        r.setTiempo2(t2);
        
        return r;
    }
    
    @Override
    public String toString(){
        return "Nombre: " + this.getNombre() + ". Velocidad en recta: " + this.getVRecta() + "km/h. Velocidad en curva: " + this.getVCurva() + "km/h.";
    }
}
