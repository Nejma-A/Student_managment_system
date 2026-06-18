import java.io.*;
import java.util.*;

public class StudentService {

    static String txtFile = "students.txt";
    static String binFile = "students.bin";
    static String objFile = "students.dat";

    static ArrayList<Student> students = new ArrayList<>();
    public static void add(Student s){        students.add(s);
        try{
         PrintWriter writer =new PrintWriter(new FileWriter(txtFile, true));

            writer.println(
                s.getId() + "," +
                s.getName() + "," +
                s.getGpa()
            );
            writer.close();

            DataOutputStream out =
            new DataOutputStream(
            new FileOutputStream(binFile, true));
            out.writeInt(s.getId());
            out.writeUTF(s.getName());
            out.writeDouble(s.getGpa());
            out.close();
            saveObject();
            System.out.println("Student added successfully");
        }
        catch(Exception e){
            System.out.println("Saving error");
        }
    }
    
    public static void displayAll(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for(Student s : students){
            s.showInfo();
        }
    }

    public static void search(int id){
        for(Student s : students){
            if(s.getId() == id){
                s.showInfo();
                return;
            }
        }
        System.out.println("Student not found");
    }

    public static void update(int id, String name, double gpa){
        for(Student s : students){
            if(s.getId() == id){
                s.update(name, gpa);
                saveObject();
                System.out.println("Updated successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public static void delete(int id){
        boolean removed =
        students.removeIf(s -> s.getId() == id);
        saveObject();
        if(removed)
            System.out.println("Deleted successfully");
        else
            System.out.println("Student not found");
    }

    public static void report(){
        if(students.isEmpty()){
            System.out.println("No data");
            return;
        }
        double total = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;

        for(Student s : students){
            total += s.getGpa();
            max = Math.max(max, s.getGpa());
            min = Math.min(min, s.getGpa());
        }
        System.out.println("\n REPORT");
        System.out.println("Total Students: " + students.size());
        System.out.println("Highest GPA: " + max);
        System.out.println("Lowest GPA: " + min);
        System.out.println("Average GPA: " + (total / students.size()));
    }

    private static void saveObject(){
        try{
          ObjectOutputStream obj = new ObjectOutputStream(new FileOutputStream(objFile));
            obj.writeObject(students);
            obj.close();
        }
        catch(Exception e){
            System.out.println("Object save error");
        }
    }

    public static void readBinary(){
        try{
            DataInputStream in =
            new DataInputStream(
            new FileInputStream(binFile));

            while(in.available() > 0){
                int id = in.readInt();
                String name = in.readUTF();
                double gpa = in.readDouble();
                System.out.println(id + " | " + name + " | " + gpa);            }
            in.close();
        }
        catch(Exception e){
            System.out.println("Binary read error");
            }
    }

    public static void backup(){
        try{
            BufferedInputStream bis =
            new BufferedInputStream(
            new FileInputStream(txtFile));
            BufferedOutputStream bos =
            new BufferedOutputStream(
            new FileOutputStream("backup.txt"));
            int data;
            while((data = bis.read()) != -1){
                bos.write(data);
            }
            bis.close();
            bos.close();
            System.out.println("Backup created");
        }
        catch(Exception e){
            System.out.println("Backup error");
        }
    }

}
