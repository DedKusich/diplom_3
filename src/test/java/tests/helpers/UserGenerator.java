package tests.helpers;

import org.apache.commons.lang3.RandomStringUtils;
import praktikum.models.User;

public class UserGenerator {
    private static final String DOMAIN = "@kysich.ru";

    public static User generateRandomUser() {
        String email = RandomStringUtils.randomAlphanumeric(10).toLowerCase() + DOMAIN;
        String password = RandomStringUtils.randomAlphanumeric(8);
        String name = RandomStringUtils.randomAlphanumeric(6);
        return new User(email, password, name);
    }

    public static User generateUserWithoutEmail() {
        String password = RandomStringUtils.randomAlphanumeric(8);
        String name = RandomStringUtils.randomAlphanumeric(6);
        return new User(null, password, name);
    }

    public static User generateUserWithoutPassword() {
        String email = RandomStringUtils.randomAlphanumeric(10).toLowerCase() + DOMAIN;
        String name = RandomStringUtils.randomAlphanumeric(6);
        return new User(email, null, name);
    }

    public static User generateUserWithoutName() {
        String email = RandomStringUtils.randomAlphanumeric(10).toLowerCase() + DOMAIN;
        String password = RandomStringUtils.randomAlphanumeric(8);
        return new User(email, password, null);
    }
}