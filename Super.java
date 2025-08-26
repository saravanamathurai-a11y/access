class Super {
    int num = 32248;
}

class NotSuper extends Super {
    int num = 234567;
    void display() {
        System.out.println(num); // super.num
    }
}

class Main3 {
    public static void main(String[] args) {
        NotSuper obj = new NotSuper();
        obj.display();
    }
}