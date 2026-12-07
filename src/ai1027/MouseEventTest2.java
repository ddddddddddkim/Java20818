//package ai1027;
//
//import center.SetFrame;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseListener;
//
//public class MouseEventTest2 extends JFrame {
//    JPanel panel = new JPanel();
//    JButton btn = new JButton("버튼");
//    JLabel lbl = new JLabel();
//
//    public MouseEventTest2(){
//        panel.add(btn);
//        add(panel);
//        add(lbl, BorderLayout.SOUTH);
//
//        btn.addMouseListener(btnMouseListener);
//
//        SetFrame.setFrame(this, "MouseEvent Programming", 300, 300);
//    }
//
//    MouseListener btnMouseListener = new MouseListener() {
//        @Override
//        public void mouseClicked(MouseEvent e) {
//            lbl.setText("버튼에 마우스가 클릭됨");
//            lbl.setForeground(Color.RED);
//        }
//
//        @Override
//        public void mousePressed(MouseEvent e) {
//            lbl.setText("버튼에 마우스가 눌림");
//            lbl.setForeground(Color.BLUE);
//        }
//
//        @Override
//        public void mouseReleased(MouseEvent e) {
//            lbl.setText("버튼에서 마우스가 떼어짐");
//            lbl.setForeground(Color.ORANGE);
//        }
//
//        @Override
//        public void mouseEntered(MouseEvent e) {
//            lbl.setText("버튼에 마우스가 들어옴");
//            lbl.setForeground(Color.GREEN);
//        }
//
//        @Override
//        public void mouseExited(MouseEvent e) {
//            lbl.setText("버튼에서 마우스가 나감");
//            lbl.setForeground(Color.GRAY);
//        }
//    };
//
//    public static void main(String[] args) {
//        new MouseEventTest();
//    }
//}
