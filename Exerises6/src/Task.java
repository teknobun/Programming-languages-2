public class Task implements Priority, Complexity {
    private String name;
    private int priorityLevel;
    private int complexityLevel;

    public Task(String name, int priority, int complexity) {
        this.name = name;
        this.priorityLevel = priority;
        this.complexityLevel = complexity;
    }


    @Override
    public void setPriority(int priority) {
        this.priorityLevel = priority;
    }

    @Override
    public int getPriority() {
        return priorityLevel;
    }


    @Override
    public void setComplexity(int complexity) {
        this.complexityLevel = complexity;
    }

    @Override
    public int getComplexity() {
        return complexityLevel;
    }

    @Override
    public String toString() {
        return String.format("Task: %-20s | Priority: %d | Complexity: %d",
                name, priorityLevel, complexityLevel);
    }
}