package diamante;

public interface B extends A{
    @Override
    default void metodoX(){
        System.out.println("Método do B");
    }
}
