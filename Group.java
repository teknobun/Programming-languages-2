import java.util.ArrayList;
import java.util.List;

public class Group extends Unit{

    private String boss;
    private List<Unit> members;

    public Group(String name, String boss){
        super(name);
        this.boss = boss;
        members = new ArrayList<>();
    }

    public void add(Unit unit){
        unit.setParent(this);
        members.add(unit);
    }

    public void remove(Unit unit) {
        members.remove(unit);
    }

    public List<Unit> getMembers(){
        return members;
    }

    @Override
    public void print(int level){
        System.out.println("  ".repeat(level) + name + " (" + boss + ")");

        for (Unit unit : members){
            unit.print(level + 1);
        }
    }
}
