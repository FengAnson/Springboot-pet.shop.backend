package com.swykc.psw;

import com.swykc.psw.util.RSAUtil;
import org.junit.jupiter.api.Test;

public class RSATest {
    @Test
    public void test01() throws Exception{
        String str = RSAUtil.encrypt("admin");
        System.out.println(str);
    }
    @Test
    public void test02() throws Exception{
        String str = RSAUtil.encrypt("123456");
        System.out.println(str);
    }

    @Test
    public void test03() throws Exception{
        String str = RSAUtil.encrypt("admin123");
        System.out.println(str);
    }
}
