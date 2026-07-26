public class ListaImprimivel <T extends Imprimivel>{
    private Object[] objetos;
    private int index;

    public ListaImprimivel(int tamanho){
        this.objetos = new Object[tamanho];
    }

    public void addObjeto(T objeto) throws ListaObjetosCheioException{
        if(this.index < this.objetos.length){
            this.objetos[index++] = objeto;
        }else{
            throw new ListaObjetosCheioException();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public String toString(){
        StringBuffer b = new StringBuffer();
        b.append("{ ");
        for(int i = 0; i < this.index; i++){
            b.append("Objeto "+i+" : "+((T) this.objetos[i]).imprimir());
            if(i+1 < this.index){
                b.append(" | ");
            }
        }
        b.append(" }");
        return b.toString();
    }
}
