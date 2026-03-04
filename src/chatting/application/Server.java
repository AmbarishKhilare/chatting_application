package chatting.application;

//Swing is Java's Extended package so we write it with x after java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.*;
import java.text.*;
import java.net.*;

public class Server implements ActionListener {

    JTextField text;
    JPanel a1;
    static Box vertical=Box.createVerticalBox();
    static JFrame f=new JFrame();
    static DataOutputStream dout;

    //Creating a server class constructor
    Server(){

        //To set Layout
        f.setLayout(null);//null means I am creating on my own

        //To divide things on the panel
        JPanel p1=new JPanel();
        p1.setBackground(new Color(7,94,84));
        //To set the position of the component since we are making it on our own
        p1.setBounds(0,0,450,70);
        p1.setLayout(null);
        f.add(p1);

        //To use images
        //This part of the code will be used again and again for images
        //Back button
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/3.png"));
        Image i2=i1.getImage().getScaledInstance(25,25,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        //We cannot directly set the image on the frame so we create a class
        JLabel back= new JLabel(i3);
        back.setBounds(5,20,25,25);
        //This way we put the components above each other (p1 is bottom and back is at top)
        p1.add(back);

        //Giving action to the back button of the application
        back.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }
        });

        //Profile
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icons/Harvey.png"));
        Image i5=i4.getImage().getScaledInstance(50,50,Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel profile= new JLabel(i6);
        profile.setBounds(40,10,50,50);
        p1.add(profile);

        //Video
        ImageIcon i7=new ImageIcon(ClassLoader.getSystemResource("icons/video.png"));
        Image i8=i7.getImage().getScaledInstance(30,30,Image.SCALE_DEFAULT);
        ImageIcon i9=new ImageIcon(i8);
        JLabel video= new JLabel(i9);
        video.setBounds(300,20,30,30);
        p1.add(video);

        //Phone
        ImageIcon i10=new ImageIcon(ClassLoader.getSystemResource("icons/phone.png"));
        Image i11=i10.getImage().getScaledInstance(35,30,Image.SCALE_DEFAULT);
        ImageIcon i12=new ImageIcon(i11);
        JLabel phone= new JLabel(i12);
        phone.setBounds(360,20,35,30);
        p1.add(phone);

        //More options
        ImageIcon i13=new ImageIcon(ClassLoader.getSystemResource("icons/3icon.png"));
        Image i14=i13.getImage().getScaledInstance(10,25,Image.SCALE_DEFAULT);
        ImageIcon i15=new ImageIcon(i14);
        JLabel more= new JLabel(i15);
        more.setBounds(420,20,10,25);
        p1.add(more);

        //To add Name or text
        JLabel name=new JLabel("Harvey");
        name.setBounds(110,15,100,18);
        name.setForeground(Color.white);
        name.setFont(new Font("SANS SARIFF", Font.BOLD,18));
        p1.add(name) ;

        JLabel status=new JLabel("Active now");
        status.setBounds(110,35,100,14);
        status.setForeground(Color.white);
        status.setFont(new Font("SANS SARIFF", Font.BOLD,14));
        p1.add(status) ;

        a1=new JPanel();
        a1.setBounds(5,75,440,570);
        f.setUndecorated(true);
        f.add(a1);

        text=new JTextField();
        text.setBounds(5,655,310,40);
        text.setFont(new Font("SANS SARIFF",Font.PLAIN,16));
        f.add(text);

        JButton send=new JButton("Send");
        send.setBounds(320,655,123,40);
        send.setBackground(new Color(7,94,84));
        send.setForeground(Color.white);
        send.addActionListener(this);
        send.setFont(new Font("SANS SARIFF",Font.PLAIN,16));
        f.add(send);

        //Setting the Frame size
        f.setSize(450, 700);
        //By Default the frame is invisible so we use
        f.setVisible(true);
        //To change the background colour of the frame
        //Color Class is included in the AWT package thus it is inportant to import it as well
        f.getContentPane().setBackground(Color.WHITE);

        //( Always the last statement ) We can set location of the Jframe to stop it from opening it from the default location
        f.setLocation(200,50);
    }

    public void actionPerformed(ActionEvent ae){

        try {
            String out=text.getText();
            JPanel p2= formatLabel(out);
            a1.setLayout(new BorderLayout());

            JPanel right= new JPanel(new BorderLayout());
            right.add(p2,BorderLayout.LINE_END);
            vertical.add(right);
            vertical.add(Box.createVerticalStrut(15));

            a1.add(vertical,BorderLayout.PAGE_START);

            dout.writeUTF(out);
            text.setText("");

            f.repaint();
            f.invalidate();
            f.validate();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static JPanel formatLabel(String out){
        JPanel panel =new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        JLabel output=new JLabel("<html><p style=\"width:150px\">"+out+"</p></html>");
        output.setFont(new Font("Tahoma",Font.PLAIN,16));
        output.setBackground(new Color(37,211,102));
        output.setOpaque(true);
        output.setBorder(new EmptyBorder(15,15,15,50));

        panel.add(output);

        Calendar cal=Calendar.getInstance();
        SimpleDateFormat sdf= new SimpleDateFormat("HH:mm");

        JLabel time=new JLabel();
        time.setText(sdf.format(cal.getTime()));

        panel.add(time);

        return panel;
    }

    //We cannot call non static function in a static functions
    public static void main(String[] args){
        new Server();

        try{
            ServerSocket skt=new ServerSocket(6001);
            while(true){
                Socket s=skt.accept();
                DataInputStream din=new DataInputStream(s.getInputStream());
                dout=new DataOutputStream(s.getOutputStream());

                while(true){
                    //This is where message is stored
                    String msg= din.readUTF();
                    JPanel panel=formatLabel(msg);

                    JPanel left=new JPanel(new BorderLayout());
                    left.add(panel, BorderLayout.LINE_START);
                    vertical.add(left);
                    f.validate();
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
