import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SwapNumbers swapNumbers=new SwapNumbers();
        swapNumbers.swap(5,6);



        CustomInterface customInterfaceToUpperCase=a -> System.out.println(a.toUpperCase());
        CustomInterface customInterfaceReverse;
        CustomInterface customInterfaceAddPrefix=a -> System.out.println("Salam " + a);

        String name="Amin";

        customInterfaceToUpperCase.print(name);
        customInterfaceAddPrefix.print(name);







        Scanner sc=new Scanner(System.in);
        System.out.println("Adınızı qeyd edin:");
        String personName=sc.nextLine();

        Person person=new Person(personName);

        System.out.println("Dəyişmək istədiyiniz ad:");
        String updateName=sc.nextLine();

        person.updatePerson(person,personName,updateName);

        System.out.println("Yeni adiniz: "+person.getName());










    }
}
