//package ai0922;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//
//public class FileWriterTest02 {
//    public static void main(String[] args) {
//     try {
//         FileInputStream fIn = new FileInputStream("fire.jpg");
//         FileOutputStream fOut = new FileOutputStream("fireCopy.jpg");
//
//         int data;
//         while ((data = fIn.read()) != -1){
//             fOut.write((byte)data);
//         }
//
//         System.out.println("이미지 복사완료");
//
//         fIn.close();
//         fOut.close();
//     }   catch (FileNotFoundException e){
//
//     }
//    }
//}
