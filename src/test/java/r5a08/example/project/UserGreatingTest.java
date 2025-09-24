package r5a08.example.project;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserGreatingTest {
    @Test
    public void when_titi_provided_should_correct_greating() throws UserGreetingFailureException {
        //Arrange


        // Act
        String expected =  "Bonjour, titi";
        String actual = UserGreating.formatGreating("titi");


        //Assert
        Assertions.assertEquals(actual, expected);

    }

    @Test
    public void when_str_is_not_empty() throws UserGreetingFailureException {
        //Arrange
        String name = "";

        // Act
        UserGreetingFailureException exception = Assertions.assertThrows(UserGreetingFailureException.class, () -> {
            UserGreating.formatGreating(name);
        });


        //Assert
        Assertions.assertEquals("str is Empty", exception.getMessage());
    }

    @Test
    public void when_str_is_over() throws UserGreetingFailureException {
        //Arrange
        String name = "12345678910";

        // Act
        UserGreetingFailureException exception = Assertions.assertThrows(UserGreetingFailureException.class, () -> {
            UserGreating.formatGreating(name);
        });


        //Assert
        Assertions.assertEquals("length is over", exception.getMessage());
    }


    @Test
    public void when_str_is_contains_special_caract() throws UserGreetingFailureException {
        //Arrange
        String name = "ilye$@";

        // Act
        UserGreetingFailureException exception = Assertions.assertThrows(UserGreetingFailureException.class, () -> {
            UserGreating.formatGreating(name);
        });


        //Assert
        Assertions.assertEquals("name contains a special caract", exception.getMessage());
    }

}
