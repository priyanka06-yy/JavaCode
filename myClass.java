import java.applet.*;
import java.awt.*;

public class myClass extends Applet{
    public void init(){
        label l1,l2,l3;
        l1 = new label();
        l2 = new label("label1");
        l3 = new label("label2");

        l1.setText("label3");
        add(l1);
        add(l2);
     
    }

    
}
