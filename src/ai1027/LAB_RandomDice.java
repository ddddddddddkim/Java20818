//package ai1027;
//
//import book_management.view.center.SetFrame;
////import center.SetFrame;
//
//import javax.swing.*;
//import java.awt.*;
//import java.util.Random;
//
//public class LAB_RandomDice extends JFrame {
//    public LAB_RandomDice(){
//        int rows = 5, cols = 5;
//        setLayout(new GridLayout(rows, cols));
//
//        Random rand = new Random();
//
//        for (int i = 0; i < rows * cols; i++) {
//            int dice = rand.nextInt(6) + 1;
//            JButton btn = new JButton(String.valueOf(dice));
//            btn.setFont(new Font("Arial", Font.BOLD, 30));
//
//            btn.addActionListener(e -> {
//                int newDice = rand.nextInt(6) + 1;
//                btn.setText(String.valueOf(newDice));
//            });
//
//            add(btn);
//        }
//
//        SetFrame SetFrame;
////        SetFrame.setFrame(this, "주사위숫자채우기", 500, 500);
//    }
//
//    public static void main(String[] args) {
//        new LAB_RandomDice();
//    }
//}
