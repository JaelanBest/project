
public class Category {
    private String name;

    public Category(String name) {
        if (name == null || name.isEmpty()) name = "Uncategorized";
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
