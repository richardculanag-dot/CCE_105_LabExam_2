package shesh;

public class Patient implements Comparable<Patient> {
    private String name;
    private int priority;
    private String condition;
    private String arrivalTime;

    public Patient(String name, int priority, String condition, String arrivalTime) {
        this.name = name;
        this.priority = priority;
        this.condition = condition;
        this.arrivalTime = arrivalTime;
    }
    public String getName() {
        return name;
    }
    public int getPriority() {
        return priority;
    }
    public String getCondition() {
        return condition;
    }
    public String getArrivalTime() {
        return arrivalTime;
    }
    @Override
    public int compareTo(Patient other) {
        if (this.priority != other.priority) {
            return this.priority - other.priority;
        }
        return this.arrivalTime.compareTo(other.arrivalTime);
    }
    @Override
    public String toString() {
        return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";		
    }
}