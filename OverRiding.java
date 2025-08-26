class Parent {
    public void display(){
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    @Override
    public void display() {
        System.out.println("Hello from Child Class");
    }
}

class Main2 {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();
    }
}