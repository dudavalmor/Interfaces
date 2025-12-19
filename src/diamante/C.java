package diamante;

public interface C extends A{
    @Override
    default void metodoX(){
        System.out.println("MétodoC");
    }
}
