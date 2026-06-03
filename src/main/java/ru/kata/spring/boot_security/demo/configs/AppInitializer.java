package ru.kata.spring.boot_security.demo.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.dto.UserCreateDto;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.List;

@Component
public class AppInitializer implements CommandLineRunner {

    private final String email;
    private final String password;
    private final UserService userService;
    private final RoleService roleService;

    public AppInitializer(@Value("${app.defaultadmin.username}") String email,
                          @Value("${app.defaultadmin.password}") String password,
                          UserService userService,
                          RoleService roleService) {
        this.email = email;
        this.password = password;
        this.userService = userService;
        this.roleService = roleService;
    }

    @Override
    public void run(String... args) throws Exception {
        Role userRole = roleService.getRole(Role.ROLE_USER);
        Role adminRole = roleService.getRole(Role.ROLE_ADMIN);
        if (userRole == null) {
            roleService.addRole(new Role(Role.ROLE_USER));
        }
        if (adminRole == null) {
            roleService.addRole(new Role(Role.ROLE_ADMIN));
        }
        UserCreateDto firstAdmin = new UserCreateDto(
                "admin",
                "admin",
                30,
                email,
                password,
                List.of(Role.ROLE_USER, Role.ROLE_ADMIN)
        );
        userService.addUser(firstAdmin);
        System.out.println("Администратор по умолчанию создан");
    }
}
