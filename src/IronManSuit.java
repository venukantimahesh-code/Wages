class Counter {
    static int shared = 0;
    int mine = 0;
    Counter() { shared++; mine++;}
}
class main {
    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();
        System.out.println(c.shared +" "+c.mine);
    }
}