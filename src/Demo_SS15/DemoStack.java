package Demo_SS15;

import java.util.Scanner;
import java.util.Stack;

public class DemoStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Game bài
        Stack<Integer> stack = new Stack<>();
        // Phương thức
        /*
        push() : thêm phần tử vào đỉnh stack
        pop() : loại bỏ phần tử ở đỉnh stack và trả về phần tử đó
        peek() : trả về phần tử ở đỉnh stack mà không loại bỏ nó
         */
        // Đầu tiên có con K có gia trị là 13
        stack.push(13);
        // Mô phòng nếu người dùng thêm con Q = 12 thì hợp lệ
        // nếu người udngf thêm J = 11 thì sẽ không hợp lệ
        // --> phải thêm những con liên tiếp

        System.out.printf("Vui lòng nhập: ");
        int elment = sc.nextInt();

        if(elment == stack.peek() - 1){
            stack.push(elment);
        } else {
            System.out.println("Không hợp lệ");
        }

        stack.push(11);;
    }
}
