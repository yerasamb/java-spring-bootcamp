public record Student(String name,int grade) implements Comparable<Student> {
     public Student(String name, int grade){
        if(name == null || name.isBlank()) throw new IllegalArgumentException("Name can not be null");
        if(grade < 0 || grade > 100) throw new IllegalArgumentException("Enter proper grade");
        this.grade = grade;
        this.name = name;
    }

    @Override
    public int compareTo(Student o){
         return this.name.compareTo(o.name);
    }
}
