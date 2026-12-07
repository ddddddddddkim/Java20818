//package ai1027;
//
//import center.CenterFrame;
//import center.CenterFrame2;
//
//import javax.swing.*;
//import java.awt.*;
//import java.util.ArrayList;
//
//public class BorderTest extends JFrame {
//    ArrayList<JButton> btnList = new ArrayList<>();
//
//    public BorderTest() {
//        super( "BorderLayout 연습");
//
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
////        JFrame의 5개의 영역에 버튼을 추가하시오.
////        1. 버튼객체 생성
////        2. JFrame의 각 위치에 추가
////  각 버튼을 클릭하면 버튼의 라벨 문자열이 선택되었다는 메세지창을 보이시오.
//        int i = 1;
//        String[] locArr = {BorderLayout.NORTH, BorderLayout.SOUTH,
//                BorderLayout.EAST, BorderLayout.WEST, BorderLayout.CENTER};
//        for (String loc:locArr){
//            JButton btn = new JButton("버튼" + i++);
//            add(loc, btn);
//            btnList.add(btn);
//
//            btn.addActionListener(e ->
//                    JOptionPane.showMessageDialog(this, btn.getText() + "이(가) 선택되었습니다.")
//            );
//        }
//        int w = 250, h = 250;
//
//        Point point = CenterFrame2.getLocation(w, h);
//        setBounds(point.x, point.y,  w, h);
//        setVisible(true);
//    }
//
//    public static void main(String[] args) {
//        new BorderTest();
//    }
//}