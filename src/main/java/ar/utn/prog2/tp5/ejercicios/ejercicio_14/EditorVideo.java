package ar.utn.prog2.tp5.ejercicios.ejercicio_14;

public class EditorVideo {

    static public void exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto);
        System.out.println("Exportando proyecto: " + render.getProyecto().getNombre() + " en formato: " + render.getFormato());
     
    }
    
}
