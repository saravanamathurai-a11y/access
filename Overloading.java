class Student {
    int id;
    String name;
    float stipend;

    Student() {}

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend){
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    void displayInfo(){
        System.out.println("ID: "+ id + "| NAME: "+ name + "| STIPEND: " + stipend);
    }
}

class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.displayInfo();
        Student student2 = new Student(010101, "Anddjn");
        student2.displayInfo();
        Student student3 = new Student(27832, "Ajkedj", 1342);
        student3.displayInfo();
    }
}