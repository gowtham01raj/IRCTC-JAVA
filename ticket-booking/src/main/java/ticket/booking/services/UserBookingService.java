package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;

import java.io.File;
import java.lang.reflect.Type;
import java.util.List;

public class UserBookingService {
    private User user;

    private List<User> userList;

    private static final String USER_PATH = "../localDb/users.json";
    private ObjectMapper objectMapper = new ObjectMapper();


    public UserBookingService(User user) {
        this.user = user;
        File users = new File(USER_PATH);

        userList = objectMapper.readValue(users, User.class);


    }
}
