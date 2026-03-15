import interfaces.Alimentar;
import interfaces.Comunicable;

public class Pulpo extends CriaturasMarinas implements Comunicable, Alimentar{
    int tentaculos;

    public Pulpo(String nombre, int tentaculos) {
        super(nombre);
        this.tentaculos = tentaculos;
    }

    @Override
    void nadar() {
        System.out.println("El pulpo "+nombre+" Esta nadando con sus "+tentaculos+" tentaculos");
    }

    @Override
    public void comunicarse() {
        System.out.println(nombre+" Saluda con sus "+tentaculos+" tentaculos");
    }

    @Override
    public void alimentar() {
        System.out.println(nombre+" esta siendo alimentado con algas marinas");
    }

}
