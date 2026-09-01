package ai0901;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class ResultFrequencyTest {
    public static void main(String[] args) {
        String[] resultArr = new String[10000];
        String comA, comB;
        String[] strings = {"가위","바위","보"};
        int aWinFreq, bWinFreq, noWinFreq; //이기거나 비긴 횟수

        for(int i = 0 ; i < resultArr.length; i++){
            Random random = new Random();
            comA = strings[random.nextInt(strings.length)];
            comB = strings[random.nextInt(strings.length)];

            if(comA.equals("가위")){
                if(comB.equals("가위")){
                    resultArr[i] = "없음";
                }
                else if(comB.equals("바위")){
                    resultArr[i] = "B";
                }
                else if(comB.equals("보")){
                    resultArr[i] = "A";
                }
            }
            if(comA.equals("바위")){
                if(comB.equals("바위")){
                    resultArr[i] = "없음";
                }
                else if(comB.equals("보")){
                    resultArr[i] = "B";
                }
                else if(comB.equals("가위")){
                    resultArr[i] = "A";
                }
            }
            if(comA.equals("보")){
                if(comB.equals("보")){
                    resultArr[i] = "없음";
                }
                else if(comB.equals("가위")){
                    resultArr[i] = "B";
                }
                else if(comB.equals("바위")){
                    resultArr[i] = "A";
                }
            }
        }

        aWinFreq = Collections.frequency(Arrays.asList(resultArr), "A");
        bWinFreq = Collections.frequency(Arrays.asList(resultArr), "B");
        noWinFreq = Collections.frequency(Arrays.asList(resultArr), "없음");

        System.out.println("A가 승리한 횟수: "+ aWinFreq + "번");
        System.out.println("B가 승리한 횟수: "+ bWinFreq + "번");
        System.out.println("비긴 횟수: "+ noWinFreq + "번");
    }
}
