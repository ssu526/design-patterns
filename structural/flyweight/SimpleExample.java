package structural.flyweight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleExample {
    public static void main(String[] args) {
        List<Tree> forest = new ArrayList<>();

        TreeType oak = TreeTypeFactory.getTreeType("oak", "Green");
        TreeType pine = TreeTypeFactory.getTreeType("Pine", "Dark Green");

        forest.add(new Tree(10, 20, oak));
        forest.add(new Tree(30, 40, pine));

        for(Tree tree: forest){
            tree.draw();
        }
    }
}

// Shared object
class TreeType {
    private String name;
    private String color;

    public TreeType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void draw(int x, int y) {
        System.out.println("Drawing " + name +
                " tree of color " + color +
                " at (" + x + ", " + y + ")");
    }
}

// Factory
class TreeTypeFactory {
    private static Map<String, TreeType> cache = new HashMap<>();

    public static TreeType getTreeType(String name, String color) {
        String key = name + ":" + color;
        if(!cache.containsKey(key)) {
            cache.put(key, new TreeType(name, color));
        }
        return cache.get(key);
    }
}

// Context(Exttrinsic state)
class Tree {
    private int x;
    private int y;
    private TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y);
    }
}