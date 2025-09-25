import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//№1
class Button {
    private int clickCount;

    public Button() {
        this.clickCount = 0;
    }

    public void click() {
        clickCount++;
        System.out.println("Button was clicked " + clickCount + " times");
    }
}

//№2
class Balance {
    private int leftWeight;
    private int rightWeight;

    public Balance() {
        this.leftWeight = 0;
        this.rightWeight = 0;
    }

    public void addLeft(int weight) {
        leftWeight += weight;
    }

    public void addRight(int weight) {
        rightWeight += weight;
    }

    public void result() {
        if (leftWeight == rightWeight) {
            System.out.println("=");
        } else if (rightWeight > leftWeight) {
            System.out.println("R");
        } else {
            System.out.println("L");
        }
    }
}

//№3
class Bell {
    private boolean isDing = true;

    public void sound() {
        if (isDing) {
            System.out.println("ding");
        } else {
            System.out.println("dong");
        }
        isDing = !isDing;
    }
}

//№4
class OddEvenSeparator {
    private List<Integer> numbers;
    private List<Integer> evenNumbers;
    private List<Integer> oddNumbers;

    public OddEvenSeparator() {
        numbers = new ArrayList<>();
        evenNumbers = new ArrayList<>();
        oddNumbers = new ArrayList<>();
    }

    public void addNumber(int number) {
        numbers.add(number);
        if (number % 2 == 0) {
            evenNumbers.add(number);
        } else {
            oddNumbers.add(number);
        }
    }

    public void even() {
        System.out.println("Even numbers: " + evenNumbers);
    }

    public void odd() {
        System.out.println("Odd numbers: " + oddNumbers);
    }
}

//№5
class Table {
    private int[][] data;
    private int rows;
    private int cols;

    public Table(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new int[rows][cols];
    }

    public int getValue(int row, int col) {
        return data[row][col];
    }

    public void setValue(int row, int col, int value) {
        data[row][col] = value;
    }

    public int rows() {
        return rows;
    }

    public int cols() {
        return cols;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(data[i][j]);
                if (j < cols - 1) {
                    sb.append(" ");
                }
            }
            if (i < rows - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public double average() {
        if (rows == 0 || cols == 0) {
            return 0.0;
        }

        int sum = 0;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += data[i][j];
                count++;
            }
        }

        return (double) sum / count;
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Демонстрация класса Button");
        Button button = new Button();
        System.out.print("Сколько раз нажать кнопку?");
        int clicks = scanner.nextInt();
        for (int i = 0; i < clicks; i++) {
            button.click();
        }

        System.out.println("\nДемонстрация класса Balance");
        Balance balance = new Balance();
        System.out.print("Введите вес для левой чаши:");
        int leftWeight = scanner.nextInt();
        balance.addLeft(leftWeight);

        System.out.print("Введите вес для правой чаши:");
        int rightWeight = scanner.nextInt();
        balance.addRight(rightWeight);

        System.out.print("Результат: ");
        balance.result();

        System.out.println("\nДемонстрация класса Bell");
        Bell bell = new Bell();
        System.out.print("Сколько раз позвонить в колокол? ");
        int bellRings = scanner.nextInt();
        for (int i = 0; i < bellRings; i++) {
            bell.sound();
        }

        System.out.println("\nДемонстрация класса OddEvenSeparator");
        OddEvenSeparator separator = new OddEvenSeparator();
        System.out.print("Сколько чисел хотите добавить? ");
        int numberCount = scanner.nextInt();

        for (int i = 0; i < numberCount; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            int num = scanner.nextInt();
            separator.addNumber(num);
        }

        separator.even();
        separator.odd();

        System.out.println("\nДемонстрация класса Table");
        System.out.print("Введите количество строк таблицы: ");
        int rows = scanner.nextInt();
        System.out.print("Введите количество столбцов таблицы: ");
        int cols = scanner.nextInt();

        Table table = new Table(rows, cols);

        System.out.println("Заполните таблицу значениями:");
        for (int i = 0; i < table.rows(); i++) {
            for (int j = 0; j < table.cols(); j++) {
                System.out.print("Элемент [" + i + "][" + j + "]: ");
                int value = scanner.nextInt();
                table.setValue(i, j, value);
            }
        }

        System.out.println("\nТаблица:");
        System.out.println(table.toString());

        System.out.println("Число строк: " + table.rows());
        System.out.println("Число столбцов: " + table.cols());

        System.out.print("Хотите прочитать значение из ячейки? (y/n): ");
        char choice = scanner.next().charAt(0);
        if (choice == 'y' || choice == 'Y') {
            System.out.print("Введите номер строки: ");
            int row = scanner.nextInt();
            System.out.print("Введите номер столбца: ");
            int col = scanner.nextInt();
            System.out.println("Значение в ячейке (" + row + "," + col + "): " + table.getValue(row, col));
        }

        System.out.println("Среднее арифметическое: " + table.average());

        scanner.close();
    }
}