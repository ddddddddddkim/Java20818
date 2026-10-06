package ai0922;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterTest01 {
    public static void main(String[] args){
        try {
            FileWriter fw = new FileWriter("myData2.txt");
            String line = "";

            line = "오늘은 추석연휴가 시작되는 전전날입니다.";
            fw.write(line + "\n");

            line = "오늘은 추석연휴가 시작되는 전날입니다.";
            fw.write(line + "\n");

            line = "오늘은 추석연휴가 시작되는 날입니다.";
            fw.write(line + "\n");

            fw.close();
            System.out.println("myData2.txt에 내용 저장 완료");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
