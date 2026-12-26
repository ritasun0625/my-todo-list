import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    // 任务类，用于表示每个待办事项
    static class Task {
        String description;
        boolean isDone;

        Task(String description) {
            this.description = description;
            this.isDone = false;
        }

        @Override
        public String toString() {
            return (isDone ? "[✔] " : "[ ] ") + description;
        }
    }
    private static void printMenu() {
        System.out.println("\n== 待办事项清单 ==");
        System.out.println("1. 添加任务");
        System.out.println("2. 浏览所有任务");
        System.out.println("3. 标记完成任务");
        System.out.println("4. 删除任务");
        System.out.println("5. 查看待办任务");
        System.out.println("6. 标记所有任务完成");
        System.out.println("7. 退出");
    }
    private static void addTask() {
        System.out.print("添加任务描述： ");
        String description = scanner.nextLine();
        tasks.add(new Task(description));
        System.out.println("任务添加成功.");
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("清单为空.");
            return;
        }
        System.out.println("\n你的任务:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void markTaskCompleted() {
        viewTasks();
        if (tasks.isEmpty()) return;
        int index = getIntInput("输入任务编号以标记为已完成: ") - 1;
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isDone = true;
            System.out.println("任务标记为已完成.");
        } else {
            System.out.println("任务编号无效.");
        }
    }

    private static void allTaskCompleted(){
        //viewTasks();
        if (tasks.isEmpty()) return;
        for (Task task : tasks) {
            task.isDone = true;
        }
        System.out.println("所有任务标记为已完成.");
        viewTasks();
    }
    private static void viewPendingTasks(){
        if (tasks.isEmpty()) return;
        boolean found = false;
        for (Task task : tasks) {
            if (!task.isDone) {
                System.out.println(task);
                found = true;
            }
        }
        if (!found) {
            System.out.println("没有待办任务.");
        }
    }
    private static void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) return;
        int index = getIntInput("删除任务编号: ") - 1;
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("任务已删除.");
        } else {
            System.out.println("任务编号无效.");
        }
    }
    // 用于存储任务的列表
    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = getIntInput("选择一个选项: ");
            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> markTaskCompleted();
                case 4 -> deleteTask();
                case 5 -> viewPendingTasks();
                case 6 -> allTaskCompleted();
                case 7 -> System.out.println("再见!");
                default -> System.out.println("选择无效，请再次尝试.");
            }
        } while (choice != 7);
    }
    private static int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("请输入有效数字。: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符
        return input;
    }
}