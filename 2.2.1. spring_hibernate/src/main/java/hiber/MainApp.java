package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.persistence.TypedQuery;
import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);


        userService.add(new User("User1", "Lastname1", "user1@mail.ru"));
        userService.add(new User("User2", "Lastname2", "user2@mail.ru"));
        userService.add(new User("User3", "Lastname3", "user3@mail.ru"));

        Car car1 = new Car("Toyota", 2020);
        Car car2 = new Car("Honda", 2021);
        Car car3 = new Car("BMW", 2022);

        List<User> userList = userService.listUsers();

        userList.get(0).setCar(car1);
        userList.get(1).setCar(car2);
        userList.get(2).setCar(car3);

        for (User user : userList) {
            userService.add(user);
        }
        context.close();
    }
}
