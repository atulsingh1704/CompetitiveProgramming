public class Practice {

    static class Test {
        String name;

        public Test(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Practice obj=new Practice();
        Test a = new Test("Kunal");
        Test b = new Test("Rahul");
    }
}