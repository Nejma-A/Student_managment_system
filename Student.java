import java.io.Serializable;
import java.time.LocalDateTime;
public class Student extends Person implements Serializable {
    private int id;
    private Department department;
    private double gpa;
    private LocalDateTime createdAt;
    public Student(
            int id,
            String name,
            Department department,
            double gpa
    ){
      super(name);

        this.id = id;
        this.department = department;
        this.gpa = gpa;
        this.createdAt = LocalDateTime.now();
    }
    public int getId(){
        return id;
   }
    public String getName(){
        return name;
    }
    public double getGpa(){
      return gpa;
    }
    public void update(
            String name,
            double gpa
    ){
        this.name = name;
        this.gpa = gpa;
    }
    @Override
    public void showInfo(){
         System.out.println(
            id + " | " +  name + " | " +department +" | GPA: " + gpa +
           " | Created: " + createdAt
        );

    }

}