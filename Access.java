class Parent2 {
    protected void a(){
        System.out.println("Protected");
    }
}

class Child2 extends Parent2 {
    private void b(){
        System.out.println("Protected");
    }
}

class Main5 {
    public static void main(String[] args) {
        Child2 obj = new Child2();
        // obj.b() ----> ERROR
        System.out.println("HELLO WORLD");
    }
}