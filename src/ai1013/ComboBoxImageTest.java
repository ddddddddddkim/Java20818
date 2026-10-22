package ai1013;

import center.CenterFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class ComboBoxImageTest extends JFrame {
    JLabel lbl = new JLabel();
    public ComboBoxImageTest() throws HeadlessException {
        setTitle("문자열 입력 컴포넌트");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        String[] items = {"강아지", "고양이", "토끼", "미어캣", "코알라"};

        JComboBox comboBox = new JComboBox(items);
        comboBox.addItemListener(comboListener);

        add(comboBox);




        int w = 350, h = 350;
        int[] locations = CenterFrame.getLocation(w, h);
        setBounds(locations[0], locations[1], w, h);
        setVisible(true);
    }

    ItemListener comboListener = new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {
            ImageIcon icon = null;
            int imagePath = 0;
            String selectedItem = (String) e.getItem();
            switch (selectedItem){
                case "강아지":
                    imagePath = 1;
                case "고양이":
                    imagePath = 2;
                case "토끼":
                    imagePath = 3;
                case "미어캣":
                    imagePath = 4;
                case "코알라":
                    imagePath = 5;
            }

            icon = new ImageIcon("pets/pet0" + imagePath + ".jpg");
            lbl.setIcon(icon);

        }
    };

    public static void main(String[] args) {

        new ComboBoxImageTest();
    }
}

