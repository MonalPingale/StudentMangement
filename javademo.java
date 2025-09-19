import java.awt.*;
public class javademo extends Frame
{
    javademo(String msg)
    {
        super(msg);
        FlowLayout f1=new FlowLayout();
        setLayout(f1);
        
      
    }
   public static void main(String ag[])
   {
       javademo j1=new javademo("mona frame");
       Button b1=new Button("Click me");
        
       j1.setVisible(true);
       j1.setSize(500,500);
      
       j1.add(b1);

   }
    
}
