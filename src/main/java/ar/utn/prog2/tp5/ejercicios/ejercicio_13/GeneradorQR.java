package ar.utn.prog2.tp5.ejercicios.ejercicio_13;

public class GeneradorQR {
    static public void generar(String valor, Usuario usuario) {
        CodigoQR qr = new CodigoQR(valor, usuario);
        System.out.println("Generando QR para: " + qr.getUsuario().getNombre() + ", Email: " + qr.getUsuario().getEmail() + ", Valor: " + qr.getValor());   
    }
}
