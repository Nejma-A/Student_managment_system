import java.util.Scanner;

public class Main {
    public static void main(String[] args){
      Scanner input=new Scanner(System.in);

       FileManager.createFile("students.txt");
        FileManager.createFile("students.bin");
        FileManager.createFile("students.dat");
        while(true){
            System.out.println(
""" STUDENT SYSTEM ====

1. Add Student
2. Search Student
3. Update Student
4. Delete Student
5. Display All Students
6. Report
7. Binary File Read
8. Backup
9. File Information
10. Exit

Choose:
"""
            );
            try{
                int choice =
                input.nextInt();
                switch(choice){
                    case 1 -> {
                      System.out.print(
                        "ID: ");
                        int id =input.nextInt();
                        System.out.print(
                        "Name: ");
                        String name =
                        input.next();
                        System.out.println(
                        "Department:");
                        
                        for(Department d :
                            Department.values()){
                            System.out.println(d);

                        }
                        Department dep =
                        Department.valueOf(
                        input.next());
                        System.out.print(
                        "GPA: ");
                        double gpa =
                        input.nextDouble();

                       StudentService.add(
                        new Student(
                        id,
                        name,
                        dep,
                        gpa
                        ));

                    }







                    // SEARCH
                    case 2 -> {


                        System.out.print(
                        "Enter ID: ");


                        int id =
                        input.nextInt();


                        StudentService.search(id);


                    }







                    // UPDATE
                    case 3 -> {


                        System.out.print(
                        "Enter ID: ");

                        int id =
                        input.nextInt();



                        System.out.print(
                        "New Name: ");


                        String name =
                        input.next();




                        System.out.print(
                        "New GPA: ");


                        double gpa =
                        input.nextDouble();




                        StudentService.update(
                        id,
                        name,
                        gpa);

                    }








                    // DELETE
                    case 4 -> {


                        System.out.print(
                        "Enter ID: ");


                        StudentService.delete(
                        input.nextInt());

                    }








                    // DISPLAY
                    case 5 -> {


                        StudentService.displayAll();


                    }









                    // REPORT
                    case 6 -> {


                        StudentService.report();


                    }









                    // BINARY READ
                    case 7 -> {


                        StudentService.readBinary();


                    }









                    // BACKUP
                    case 8 -> {


                        StudentService.backup();


                    }









                    // FILE INFO
                    case 9 -> {


                        FileManager.showFileInfo(
                        "students.txt");


                    }








                    case 10 -> {


                        System.out.println(
                        "Goodbye");


                        System.exit(0);


                    }





                    default -> {

                        System.out.println(
                        "Invalid choice");

                    }



                }



            }
            catch(Exception e){


                System.out.println(
                "Invalid input. Try again");


                input.nextLine();

            }



        }



    }

}