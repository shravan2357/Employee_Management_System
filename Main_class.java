package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame {
    Main_class(){

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2=i1.getImage().getScaledInstance(1170,650,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        img.setBounds(0,0,1170,650);
        add(img);

        JLabel heading=new JLabel("Employee Management System");
        heading.setBounds(350,155,500,40);
        heading.setFont(new Font("Relay",Font.BOLD,25));
        img.add(heading);

        JButton add=new JButton("Add Employee");
        add.setBounds(330,270,150,40);
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                setVisible(false);
                new AddEmployee();
            }
        });
        img.add(add);

        JButton view=new JButton("View Employee");
        view.setBounds(600,270,150,40);
        view.setForeground(Color.WHITE);
        view.setBackground(Color.BLACK);
        view.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                setVisible(false);
                new ViewEmployee();
            }
        });
        img.add(view);


        JButton rem=new JButton("Remove Employee");
        rem.setBounds(460,400,150,40);
        rem.setForeground(Color.WHITE);
        rem.setBackground(Color.BLACK);
        rem.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                setVisible(false);
                new RemoveEmployee();
            }
        });
        img.add(rem);


        setSize(1170,650);
        setLocation(200,100);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Main_class();
    }
}
