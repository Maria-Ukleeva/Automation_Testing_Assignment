package utils;

import com.github.javafaker.Faker;

public class TestDataGenerator {
    private static final Faker faker = new Faker();


    public static User generateUserData() {
        return new User(
                faker.name().firstName(),
                faker.job().title()
        );
    }
}