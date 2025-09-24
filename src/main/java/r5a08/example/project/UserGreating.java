package r5a08.example.project;

public class UserGreating {

    public static String formatGreating(String name) throws UserGreetingFailureException {
        if (name == null || name.isEmpty()){
            throw new UserGreetingFailureException("str is Empty");
        }

        if (name.length() > 10) {
            throw new UserGreetingFailureException("length is over");
        }

        if (!name.matches("[a-zA-Z0-9]+")){
            throw new UserGreetingFailureException("name contains a special caract");
        }
            return "Bonjour, " + name;
        }
}

