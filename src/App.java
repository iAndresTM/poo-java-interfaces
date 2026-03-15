public class App {
    public static void main(String[] args) throws Exception {
        Delfin delfin = new Delfin("Dulphy");
        Pulpo pulpo = new Pulpo("Pol", 12);
        
        delfin.nadar();
        delfin.alimentar();
        delfin.comunicarse();
        
        pulpo.nadar();
        pulpo.alimentar();
        pulpo.comunicarse();
    }
}
