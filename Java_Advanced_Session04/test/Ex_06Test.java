import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Ex_06Test {

    Ex_06 service = new Ex_06();

    @Test
    void shouldUpdateProfileSuccessfullyWhenEmailAndBirthDateValid() {

        User existing = new User("old@gmail.com", LocalDate.of(2000,1,1));
        UserProfile newProfile =
                new UserProfile("new@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();
        users.add(existing);

        User result = service.updateProfile(existing, newProfile, users);

        assertNotNull(result);
        assertSame(existing, result);
        assertEquals("new@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(1999,1,1), result.getBirthDate());
    }


    @Test
    void shouldRejectUpdateWhenBirthDateInFuture() {

        User existing = new User("user@gmail.com", LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com", LocalDate.now().plusDays(1));

        List<User> users = List.of(existing);

        User result = service.updateProfile(existing, newProfile, users);

        assertNull(result);
    }

    @Test
    void shouldRejectUpdateWhenEmailDuplicated() {

        User existing = new User("user@gmail.com", LocalDate.of(2000,1,1));
        User other = new User("duplicate@gmail.com", LocalDate.of(1995,1,1));

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = List.of(existing, other);

        User result = service.updateProfile(existing, newProfile, users);

        assertNull(result);
    }

    @Test
    void shouldAllowUpdateWhenEmailUnchanged() {

        User existing = new User("user@gmail.com", LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("user@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = List.of(existing);

        User result = service.updateProfile(existing, newProfile, users);

        assertNotNull(result);
    }

    @Test
    void shouldUpdateWhenUserListEmpty() {

        User existing = new User("user@gmail.com", LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing, newProfile, users);

        assertNotNull(result);
    }

    @Test
    void shouldRejectWhenEmailDuplicateAndBirthDateFuture() {

        User existing = new User("user@gmail.com", LocalDate.of(2000,1,1));
        User other = new User("duplicate@gmail.com", LocalDate.of(1995,1,1));

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com", LocalDate.now().plusDays(1));

        List<User> users = List.of(existing, other);

        User result = service.updateProfile(existing, newProfile, users);

        assertNull(result);
    }
}
