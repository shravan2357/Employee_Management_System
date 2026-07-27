package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login extends JFrame implements ActionListener {
    JTextField tusername;
    JPasswordField tpassword;
    JButton login,back;
    Login(){

        JLabel username=new JLabel("Username");
        username.setBounds(40,20,100,30);
        add(username);

        tusername=new JTextField();
        tusername.setBounds(140,20,150,30);
        add(tusername);

        JLabel password=new JLabel("Password");
        password.setBounds(40,70,100,30);
        add(password);

        tpassword=new JPasswordField();
        tpassword.setBounds(140,70,150,30);
        add(tpassword);

        login=new JButton("LOGIN");
        login.setBounds(100,140,180,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        add(login);
        login.addActionListener(this);

        back=new JButton("BACK");
        back.setBounds(100,180,180,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        back.addActionListener(this);

        ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22=i11.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i33=new ImageIcon(i22);
        JLabel img1=new JLabel(i33);
        img1.setBounds(350,10,600,300);
        add(img1);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2=i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);

        setSize(600,300);
        setLayout(null);
        setLocation(400,200);
        setVisible(true);



    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==login)
        {
            String username=tusername.getText();
            String password=tpassword.getText();
            try{
                conn conn=new conn();
                String queary="select *from login where username='"+username+"' and password='"+password+"' ";
                ResultSet resultset=conn.statement.executeQuery(queary);
                if(resultset.next()){
                    setVisible(false);
                    new Main_class();
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                }

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new Login();
    }
}
