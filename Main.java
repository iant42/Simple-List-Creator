package org.example;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<String> listEntry = new ArrayList<String>();
        Scanner newScan = new Scanner(System.in);
        System.out.println("Create Read Update Delete or Close");
        String text = newScan.nextLine();
        while(!text.equals("Close"))
         {





        if (text.equals("Create")) {
            System.out.println("Enter name for new list entry");
            listEntry.add(newScan.nextLine()); // convert to string?
            System.out.println(listEntry);


        } else if (text.equals("Read")) {
            for (int i = 0; i < listEntry.size(); i++) {
                System.out.println((i + 1) + listEntry.get(i)); // this might be wrong
            }


        } else if (text.equals("Update")) {
            System.out.println("Select the number of the entry you wish to change");
            //need to add a number to every entry so it can be referenced? Where to declare variable? need to take into
            //account that the array starts at (0)
            for (int i = 0; i < listEntry.size(); i++) {
                System.out.println((i + 1) + listEntry.get(i)); //might be wrong?
            }


            int j = newScan.nextInt();
            listEntry.remove(j + 1);
            System.out.println("Write the text you would prefer here instead");
            //need something in case of user exiting before finishing this?

            String updatedEntry = newScan.nextLine();
            listEntry.set(j + 1, updatedEntry); // might be wrong?

            //need to delete old value and add in new one
        } else if (text.equals("Delete")) {
            System.out.println("Select the number of the entry you wish to delete." +
                    "To delete the entire list, type 'all'"); // clear list? or delete array
            String allorNot = newScan.nextLine();
            if (allorNot.equals("all")) { // can i use the text variable here too?
                listEntry.clear();
                System.out.println("Everything has been deleted");
            } else {


                for (int i = 0; i < listEntry.size(); i++) {
                    String listedEntry = listEntry.get(i);
                    System.out.println((i + 1) + listedEntry); // might need to make something here a string first
                }
                int j = newScan.nextInt(); // need to make it so they only enter numbers
                listEntry.remove(j + 1);

            }
        } else {
            System.out.println("input not recognized, please enter Create Read Update or Delete");

        }
    }
        System.out.println("Closing Application");
}
}
/* Concept:
 To create a TO-DO app, need: scanner to bring in text, some data structure to hold (how to organize, newest
 first/last? or maybe options for stuff like alphabetical
 Automatically fill in with bullet points? Cross out completed entries by _______
 Use a GUI? otherwise... would have to print out entire list (or only print things still undone) and then can add GUI
 after.
 Ability to make multiple lists? Based on date?
 Remember CRUD options - create read update delete
 Maybe have the system at one level always print "type add, view, change, delete" or something,*/

/* Execution:
What kind of classes do we need? Should list entries be their own class?

Before GUI: Ask user if they want to create, view list, change list, or delete entry. If create:



 */

/*
stuff that still needs to be added later:
ability to create an entirely new list, delete multiple entries at once,
//make entry not case sensitive


 */