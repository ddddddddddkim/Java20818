package ai0929;

public class RunTimeExceptionTest2 {
    public static void main(String[] args) {
        int[] results = {10, 20, 30};

        try {
            System.out.println(results[7]);
            results[1] = 600/0;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("배열의 인덱스가 범위를 벗어났습니다.");
        } catch (ArithmeticException e) {
            System.out.println("나눗셈 연산식에서 나누는 수는 0이면 안됩니다.");
        }
    }
}
