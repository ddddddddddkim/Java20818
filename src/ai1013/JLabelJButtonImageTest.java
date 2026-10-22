package ai1013;

import center.CenterFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JLabelJButtonImageTest extends JFrame {
    ImageIcon lblIcon = new ImageIcon("imgs/spinosaurus.jpg");
    JLabel lbl = new JLabel();
    boolean flag = true;



    public JLabelJButtonImageTest(){
        setTitle("ImageIcon 설정 컴포넌트");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        ImageIcon btnIcon = new ImageIcon("imgs/img0.png");
        JButton btn = new JButton("Click here", btnIcon);
        btn.addActionListener(btnListener);



        add("North", btn);
        add("Center", lbl);

        int w=350, h=350;
        int[] locations = CenterFrame.getLocation(w, h);
        setBounds(locations[0], locations[1], w, h);//setLocation(x, y)+ setSize(w, h)
        setVisible(true);
    }
    ActionListener btnListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            lbl.setIcon(lblIcon);
            flag = false;

        }
    };
    public static void main(String[] args) {

    }
}
