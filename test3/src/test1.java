class Plant {
    void vinyas() {
        System.out.println("Plant is small and absorbing sunlight");
    }
}

class Tree extends Plant {
    void develop() {
        System.out.println("Tree is developing fruit");
    }
}

class Graphtree extends Tree {
    void fruit() {
        System.out.println("The fruit is giving grapes");
    }
}

public class test1 {
    public static void main(String args[]) {
        Graphtree gt = new Graphtree();
        gt.vinyas();
        gt.develop();
        gt.fruit();
    }
}