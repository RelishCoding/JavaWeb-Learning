package com.atguigu.schedule;

import com.atguigu.schedule.pojo.SysUser;
import org.junit.Test;

public class LombokTest {
    @Test
    public void testAnnotation() {
        SysUser user1 = new SysUser(1, "admin", "admin");
        System.out.println(user1.getUid());
        System.out.println(user1.getUsername());
        System.out.println(user1.getUserPwd());

        SysUser user2 = new SysUser();
        user2.setUid(2);
        user2.setUsername("test");
        user2.setUserPwd("test");
        System.out.println(user2.toString());
        System.out.println(user1.equals(user2));
    }
}
