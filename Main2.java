package org.example;
import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.reflect.Array.set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main2 {
    /*public static Boolean emptyCheck(ArrayList<String> listEntry)
    {

        return listEntry.isEmpty();

    } */
    /*public static ArrayList<String> numberedList(ArrayList<String> listEntry)
    {
        ArrayList<String> output = new ArrayList<String>;
        for (int i = 0; i < listEntry.size(); i++) {

            output.add((i + 1) + " " + listEntry.get(i));
            return output;
        }
    }*/ //do i need this?

    public static void main(String[] args) {


        ArrayList<String> listEntry = new ArrayList<String>();
        Scanner newScan = new Scanner(System.in);
        System.out.println("Create Read Update Delete or Close");
        ArrayList<String> Inputs = new ArrayList<String>();
        Inputs.add("Create");
        Inputs.add("Read");
        Inputs.add("Update");
        Inputs.add("Delete");
        Inputs.add("Close");

        String text = newScan.nextLine();
       if (!Inputs.contains(text))
       {
           System.out.println("input not recognized, please enter Create Read Update or Delete");
       }
       if (text.equals("Close"))
       {
           System.out.println("Closing Application");
       }
        while(!text.equals("Close"))
         {

             //current list entry empty, print that, else... maybe need to make its own method?)
            /* if (emptyCheck())
             {
                         System.out.println("The current list is empty.");
             }*/

             if (listEntry.isEmpty())
             {
                 System.out.println("The current list is empty.");
             }

             else {
                 System.out.println("The current list is:");
                 for (int i = 0; i < listEntry.size(); i++) {
                     System.out.println((i + 1) + " " + listEntry.get(i));


                 }
                 System.out.println("Create Read Update Delete or Close");
                 text = newScan.nextLine();
             }


             if (!Inputs.contains(text))
             {
                 System.out.println("input not recognized.");
             }

        if (text.equals("Create")) {
            System.out.println("Enter name for new list entry");

            listEntry.add(newScan.nextLine()); // convert to string?
            System.out.println(listEntry);

        }

        else if (text.equals("Read")) {
            for (int i = 0; i < listEntry.size(); i++) {
                System.out.println((i + 1) + " " + listEntry.get(i)); // this might be wrong
                //numberedList(listEntry);
               // System.out.println(output);
            }

        }
        else if (text.equals("Update")) {
            System.out.println("Select the number of the entry you wish to change");
            //need to add a number to every entry so it can be referenced? Where to declare variable? need to take into
            //account that the array starts at (0)
           /* for (int i = 0; i < listEntry.size(); i++) {
                System.out.println((i + 1) + listEntry.get(i)); //might be wrong? just print list entry i think
            } */
            for (int i = 0; i < listEntry.size(); i++) {
                System.out.println((i + 1) + " " + listEntry.get(i)); // this might be wrong
            }

            int j = newScan.nextInt();
            newScan.nextLine(); //need to have this when using nextInt because its empty for some reason


            //listEntry.remove(j + 1);
            System.out.println("Write the text you would prefer here instead");
            //need something in case of user exiting before finishing this?

            String updatedEntry = newScan.nextLine();
            listEntry.set(j - 1, updatedEntry); // might be wrong?


            //need to delete old value and add in new one
        }
        else if (text.equals("Delete")) {
            System.out.println("Select the number of the entry you wish to delete." +
                    "To delete the entire list, type 'all'"); // clear list? or delete array
            String allorNot = newScan.nextLine();
            if (allorNot.equals("all")) { // can i use the text variable here too?
                listEntry.clear();
                System.out.println("Everything has been deleted");
            } else {

            //System.out.println(listEntry);
                for (int i = 0; i < listEntry.size(); i++) {
                    String listedEntry = listEntry.get(i);
                    System.out.println((i + 1) + listedEntry); // might need to make something here a string first
                } //i think just print listEntry here
                int j = newScan.nextInt(); // need to make it so they only enter numbers
                listEntry.remove(j - 1);

            }
        }
        else if (text.equals("Close")) {
            System.out.println("Closing Application");
        }

        /*else {
            System.out.println("input not recognized, please enter Create Read Update or Delete");
        }*/
    }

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
Need to add numbers



 */

/*
stuff that still needs to be added later:
ability to create an entirely new list, delete multiple entries at once,
//make entry not case sensitive


 */