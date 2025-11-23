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


        Car car1 = new Car("Toyota", 2020);
        Car car2 = new Car("Honda", 2021);
        Car car3 = new Car("BMW", 2022);

        userService.add(new User("User1", "Lastname1", "user1@mail.ru", car1));
        userService.add(new User("User2", "Lastname2", "user2@mail.ru", car2));
        userService.add(new User("User3", "Lastname3", "user3@mail.ru", car3));


        System.out.println("***СПИСОК ПОЛЬЗОВАТЕЛЕЙ***");
        List<User> listUsers = userService.listUsers();
        for (int i = 0; i < listUsers.size(); i++) {
            User user = listUsers.get(i);
            System.out.printf("%d.%s %s%n", i + 1, user.getFirstName(), user.getLastName());
            System.out.printf("Email: %s%n", user.getEmail());
            if (user.getCar() != null) {
                System.out.printf("Автомобиль: %s %d года%n",
                        user.getCar().getModel(), user.getCar().getSeries());
            }
            System.out.println("-".repeat(40));
        }

        System.out.println("\nПОИСК ПО АВТОМОБИЛЮ:");
        System.out.println("=".repeat(40));
        User foundUser = userService.findUserByCarModelAndSeria("Toyota", 2020);
        if (foundUser != null) {
            System.out.println("Найден пользователь:");
            System.out.printf("Имя: %s %s%n", foundUser.getFirstName(), foundUser.getLastName());
            System.out.printf("Email: %s%n", foundUser.getEmail());
            System.out.printf("Автомобиль: %s %d года%n",
                    foundUser.getCar().getModel(), foundUser.getCar().getSeries());
        } else {
            System.out.println("Пользователь не найден");
        }


        System.out.println("=".repeat(60));
        context.close();
    }
}
