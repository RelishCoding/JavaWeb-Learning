package com.atguigu.schedule;

import com.atguigu.schedule.util.MD5Util;
import org.junit.Test;

public class MD5UtilTest {
    @Test
    public void testEncrypt(){
        String encrypt = MD5Util.encrypt("123456");
        System.out.println(encrypt);
    }
}
