public class MyClass {

    // Публичные методы (игнорируются даже при наличии аннотации)
    @Repeat(times = 2)
    public void publicMethod1() {
        System.out.println("Публичный метод 1");
    }

    public void publicMethod2() {
        System.out.println("Публичный метод 2");
    }

    // Защищённые методы (вызываются только аннотированные)
    @Repeat(times = 2)
    protected void protectedMethod1(String text) {
        System.out.println("Защищённый метод 1: " + text);
    }

    @Repeat(times = 3)
    protected void protectedMethod2(int number) {
        System.out.println("Защищённый метод 2: " + number);
    }

    protected void protectedMethod3(boolean flag) {
        System.out.println("Защищённый метод 3 (без аннотации): " + flag);
    }

    // Приватные методы (вызываются только аннотированные)
    @Repeat(times = 2)
    private void privateMethod1(String name) {
        System.out.println("Приватный метод 1: " + name);
    }

    @Repeat(times = 4)
    private void privateMethod2(int a, int b) {
        System.out.println("Приватный метод 2: " + (a + b));
    }

    private void privateMethod3(double val) {
        System.out.println("Приватный метод 3 (без аннотации): " + val);
    }
}
