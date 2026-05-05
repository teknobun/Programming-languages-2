public abstract class Unit {

    protected String name;
    protected Group parent;

    public Unit(String name) {
        this.name = name;
    }

    public abstract void print(int level);

    public String getName() {
        return name;
    }

    public void setParent(Group parent) {
        this.parent = parent;
    }

    public Group getParent() {
        return parent;
    }
}