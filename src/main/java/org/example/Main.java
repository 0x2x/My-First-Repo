package org.example;

import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


/*

This is for HashMap practice.
and to commit something simple.
set <Key name> <value>
get <Key name>
delete <key name>

*/
public class Main {
    static void main() {
        HashMap<String, StringBuilder> DataBase = new HashMap<>();

        String Head = """
                BASIC HashMap Database
                """;
        IO.println(Head);
        do {
            String Sentence = IO.readln(":");
            String[] Arguments = Sentence.split(" ");
            String KeyName = Arguments[1];

            switch (Arguments[0].toLowerCase()) {
                case "set":
                    StringBuilder ArgResult = new StringBuilder();
                    for (int i = 2; i < Arguments.length; i++) {
                        ArgResult.append(Arguments[i]).append(" ");
                    }
                    IO.println(ArgResult);
                    IO.println(String.format("Saved key %s with Value %s", KeyName, ArgResult));
                    DataBase.put(KeyName, ArgResult);
                    break;
                case "get":
                    if (DataBase.get(String.format("%s", KeyName)).isEmpty()) {
                        IO.println("No result");
                    } else {
                        StringBuilder Result = DataBase.get(String.format("%s", KeyName.strip()));
                        if (Result != null) {
                            IO.println(Result);
                        }else {
                            IO.println(String.format("Couldn't find %s in hash map.", KeyName.strip()));
                        }
                    }
                    break;
                case "delete":
                    if (Arguments[1].isEmpty()) {
                        if (DataBase.isEmpty()) {
                            IO.println("Database is empty.");
                        } else {
                            DataBase.clear();
                            IO.println("Database is now empty.");

                        }
                    } else {
                        if ( DataBase.get(String.format("%s", KeyName.strip())) != null) {
                            DataBase.remove(KeyName.strip());
                            IO.println(String.format("Removed %S", KeyName));
                        }else {
                            IO.println(String.format("Couln't find %s in hash map.", KeyName.strip()));
                        }
                    }
                    break;
                default:
                    IO.println("Only usage Set, Get, Delete");
            }

        } while (true);


    }
}
