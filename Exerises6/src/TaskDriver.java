public class TaskDriver {
    public static void main(String[] args) {
        Task t1 = new Task("Finish Java Homework", 1, 8);
        Task t2 = new Task("Wash Dishes", 5, 2);

        System.out.println(t1);
        System.out.println(t2);


        System.out.println("\nUpdating 'Wash Dishes' stats...");
        t2.setPriority(3);
        t2.setComplexity(4);

        System.out.println("Updated " + t2);
    }
}