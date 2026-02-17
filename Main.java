import java.util.*;

public class Main {

    public static void reset(HashMap<Integer, Character> set, int size) {
        for (int i = 0; i < size; i++) {
            set.put(i, '.');
        }
    }

    public static void display(HashMap<Integer, Character> set, int size, int n) {
        for (int i = 1; i <= set.size(); i++) {
            if(i % n == 1) System.out.print("|");
            if (set.get(i - 1) == '.') {
                System.out.printf(" %2d |", i);
            } else if (set.get(i - 1) == 'a') {
                System.out.printf(" %2s |", "X");
            } else {
                System.out.printf(" %2s |", "O");
            }
            if (i % n == 0)
                System.out.println();
        }
    }

    public static boolean check(boolean[][] arr, int rows, int cols) {

        for (int row = 0; row < rows; row++) {
            boolean allTrue = true;
            for (int col = 0; col < cols; col++) {
                if (!arr[row][col]) {
                    allTrue = false;
                    break;
                }
            }
            if (allTrue)
                return true;
        }

        for (int col = 0; col < cols; col++) {
            boolean allTrue = true;
            for (int row = 0; row < rows; row++) {
                if (!arr[row][col]) {
                    allTrue = false;
                    break;
                }
            }
            if (allTrue)
                return true;
        }

        boolean allTrue = true;
        for (int i = 0; i < cols; i++) {
            if (!arr[i][i]) {
                allTrue = false;
                break;
            }
        }
        if (allTrue)
            return true;

        allTrue = true;
        for (int i = 0; i < cols; i++) {
            if (!arr[i][cols - 1 - i]) {
                allTrue = false;
                break;
            }
        }
        if (allTrue)
            return true;

        return false;
    }

    public static void update(HashMap<Integer, Character> set, boolean[][] usr1, boolean[][] usr2, int size, int rows,
            int cols) {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int index = row * cols + col;
                if (usr1[row][col] && set.get(index) == '.') {
                    set.put(index, 'a');
                }

                if (usr2[row][col] && set.get(index) == '.') {
                    set.put(index, 'b');
                }
            }
        }
    }


    public static void setPosition(boolean[][] arr, int rows, int cols, int position) {
        int row = (position - 1) / cols;
        int col = (position - 1) % cols;
        arr[row][col] = true;
    }
    
    public static boolean exist(boolean[][] arr, int rows, int cols, int position) {
        int row = (position - 1) / cols;
        int col = (position - 1) % cols;

        // if (arr[row][col])
        //     return true;

        return arr[row][col];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int n = 3;
        int rows = n;
        int cols = n;
        int size = rows * cols;
        HashMap<Integer, Character> set = new HashMap<>();
        boolean[][] usr1 = new boolean[rows][cols];
        boolean[][] usr2 = new boolean[rows][cols];
        reset(set, size);


        boolean turn = true;
        System.out.print("\033[H\033[2J");
        System.out.flush();
        display(set, size, n);

        boolean won = false;
        while (!won) {

            if (turn) {
                System.out.print("Enter a number to place 'X': ");
                int position = sc.nextInt();
                if (position <= size) {
                    if (!exist(usr2, rows, cols, position) && !exist(usr1, rows, cols, position)) {
                        setPosition(usr1, rows, cols, position);
                        update(set, usr1, usr2, size, rows, cols);
                        if (check(usr1, rows, cols)) {
                            System.out.print("\033[H\033[2J");
                            System.out.flush();
                            display(set, size, n);
                            won = true;
                            System.out.println("'X' WON yayy!!");

                            continue;
                        }
                        turn = false;
                    } else {
                        System.out.println("Already exist.");
                    }
                }
            }
            else {
                System.out.print("Enter a number to place 'O': ");
                int position = sc.nextInt();
                if (position <= size) {
                    if (!exist(usr1, rows, cols, position) && !exist(usr2, rows, cols, position)) {
                        setPosition(usr2, rows, cols, position);
                        update(set, usr1, usr2, size, rows, cols);
                        if (check(usr2, rows, cols)) {
                            System.out.print("\033[H\033[2J");
                            System.out.flush();
                            display(set, size, n);
                            won = true;
                            System.out.println("'O' WON yayy!!");

                            continue;
                        }
                        turn = true;
                    } else {
                        System.out.println("Already exist.");
                    }
                }
            }
            System.out.print("\033[H\033[2J");
            System.out.flush();
            display(set, size, n);
        }

        sc.close();
    }
}