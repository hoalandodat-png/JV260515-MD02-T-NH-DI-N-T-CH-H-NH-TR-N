package session01;
import java.sql.SQLOutput;
import java.util.Scanner;
public class Bai1 {
    public static void main(String[] args) {
        final float PI = 3.14f;
        float r;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập bán kfloính của hình tròn: ");
        r=Float.parseFloat(sc.nextLine());
        float perimeter = PI*r*r;
        System.out.println("Diện tích hình tròn là: "+ perimeter);
    }
}
