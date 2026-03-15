public abstract class CriaturasMarinas {
    String nombre;
    
    public CriaturasMarinas(String nombre){
        this.nombre = nombre;
    }

    //obliga a sobreescribir en las clases que heredan de las criaturas marinas
    abstract void nadar();
}
