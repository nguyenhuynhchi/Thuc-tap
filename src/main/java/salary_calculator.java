import java.math.BigDecimal;
import java.util.Scanner;

public class salary_calculator {

    public static BigDecimal calculateSalary(BigDecimal hourlySalary, int monthlyWorkHours) {
        return hourlySalary.multiply(BigDecimal.valueOf(monthlyWorkHours));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập lương theo giờ: ");
        BigDecimal hourlySalary = scanner.nextBigDecimal();

        System.out.print("Nhập số giờ làm trong tháng: ");
        int monthlyWorkHours = scanner.nextInt();

        BigDecimal salary = calculateSalary(hourlySalary, monthlyWorkHours);
        System.out.println("Tổng lương: " + salary);

        scanner.close();

    }
}
