package petstore.data;

import petstore.models.User;

public final class UserTestData {
    private UserTestData() {}

    public static User uniqueUser() {
        int id = (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
        String suffix = String.valueOf(System.currentTimeMillis());

        return new User(
                id,
                "e_user_" + suffix,
                "first_" + suffix,
                "last_" + suffix,
                "email_" + suffix + "@gmail.com",
                "pass_" + suffix,
                "phone_" + suffix,
                0
        );
    }

    public static User updated(User base) {
        return new User(
                base.getId(),
                base.getUsername(),
                base.getFirstName() + "_upd",
                base.getLastName() + "_upd",
                "updated_" + base.getEmail(),
                base.getPassword(),
                base.getPhone(),
                base.getUserStatus()
        );
    }

}
