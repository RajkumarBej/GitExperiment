public class Student{
    int id=1001;
    String name="surya";
    public static void main(String[] args) {
        Student std=new Student();
        std.message();
    }

    public void message(){
         System.out.println("id= "+id);
         System.out.println("name= "+name);
    }
}