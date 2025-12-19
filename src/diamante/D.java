package diamante;

public class D implements B, C{
    @Override
    public void metodoX(){
        B.super.metodoX();
        C.super.metodoX();
    }
}
