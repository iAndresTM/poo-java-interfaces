import interfaces.Alimentar;
import interfaces.Comunicable;

public class Delfin extends CriaturasMarinas implements Comunicable, Alimentar{
    
    public Delfin(String nombre) {
        super(nombre);
    }

    @Override
    void nadar() {
        System.out.println(nombre + " esta nadando muy agusto moviendo su cola muy feliz");
    }

    @Override
    public void comunicarse() {
        System.out.println(nombre+" hace sonidos para comunicarse con sus hermanos");
    }

    @Override
    public void alimentar() {
        System.out.println(nombre+" Esta siendo alimentado con hielos bien ricos y peces");
    }
}
