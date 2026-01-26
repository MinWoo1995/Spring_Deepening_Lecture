package com.example.spring_deepening_filter.data;

import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.common.enums.UserRoleEnum;

public class UserFixture {
    public static String DEFAULT_USERNAME = "전민우";
    public static String DEFAULT_PASSWORD = "1234";
    public static String DEFAULT_EMAIL = "test@naevr.com";

    User testUser = new User(DEFAULT_USERNAME, DEFAULT_PASSWORD,DEFAULT_EMAIL, UserRoleEnum.ADMIN);

    public static User createUserAdminRole(){
        return new User(DEFAULT_USERNAME,DEFAULT_PASSWORD,DEFAULT_EMAIL, UserRoleEnum.ADMIN);
    }

    public static User createUserNormalRole(){
        return new User(DEFAULT_USERNAME,DEFAULT_PASSWORD,DEFAULT_EMAIL, UserRoleEnum.NORMAL);
    }

}
