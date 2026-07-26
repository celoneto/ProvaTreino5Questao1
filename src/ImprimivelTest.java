import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ImprimivelTest {
    @Test
    public void inserirObjetoTest(){
        Imprimivel pessoa1 = new Pessoa();
        Imprimivel produto1 = new Produto();
        Imprimivel empresa1 = new Empresa();
        ListaImprimivel<Imprimivel> lista = new ListaImprimivel<>(3);
        try{
            lista.addObjeto(pessoa1);
            lista.addObjeto(produto1);
            lista.addObjeto(empresa1);
            assertEquals("{ Objeto 0 : Pessoa | Objeto 1 : Produto | Objeto 2 : Empresa }", lista.toString());
        }catch(ListaObjetosCheioException l){

        }
    }

    @Test
    public void inserirObjetoExceptionTest(){
        Imprimivel pessoa1 = new Pessoa();
        Imprimivel pessoa2 = new Pessoa();
        Imprimivel produto1 = new Produto();
        Imprimivel empresa1 = new Empresa();
        ListaImprimivel<Imprimivel> lista = new ListaImprimivel<>(3);
        try{
            lista.addObjeto(pessoa1);
            lista.addObjeto(produto1);
            lista.addObjeto(empresa1);
            lista.addObjeto(pessoa2);
        }catch(ListaObjetosCheioException l){
            l.printStackTrace();
        }
    }

    @Test
    public void inserirUmObjetoTest(){
        Imprimivel pessoa1 = new Pessoa();
        ListaImprimivel<Imprimivel> lista = new ListaImprimivel<>(3);
        try{
            lista.addObjeto(pessoa1);
            assertEquals("{ Objeto 0 : Pessoa }", lista.toString());
        }catch(ListaObjetosCheioException l){
        }
    }

    @Test
    public void inserirObjetoVazioTest(){
        Imprimivel pessoa1 = new Pessoa();
        ListaImprimivel<Imprimivel> lista = new ListaImprimivel<>(1);
        assertEquals("{  }", lista.toString());
    }

}
