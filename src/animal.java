public class animal {
    protected String name;

    public animal(String name) {
        this.name = name;
    }

    public void eat(String food) {
        System.out.println(name + " eating " + food);
    }
}
