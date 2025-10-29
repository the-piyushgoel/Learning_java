class edmo{
    public static void main(String[] args) throws InterruptedException {
        taskone();
    }
    public static void taskone() throws InterruptedException {
        tasktwo();
    }
    public static void tasktwo() throws InterruptedException {
        System.out.println("Hello 0 ms");
        Thread.sleep(20000);
        System.out.println("Hello 2001 ms");
    }
}