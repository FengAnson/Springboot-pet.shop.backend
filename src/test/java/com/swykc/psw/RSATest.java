//package com.swykc.psw;
//
//import com.swykc.psw.util.RSAUtil;
//import org.junit.jupiter.api.Test;
//
//import java.security.NoSuchAlgorithmException;
//
//public class RSATest {
//    @Test
//    public void test01() {
//        String str = RSAUtil.encrypt("admin");
//        System.out.println(str);
//    }
//    @Test
//    public void test02() {
//        String str = RSAUtil.encrypt("123456");
//        System.out.println(str);
//    }
//
//    @Test
//    public void test03() {
//        String str = RSAUtil.encrypt("admin123");
//        System.out.println(str);
//    }
//
//    @Test
//    public void test04() throws NoSuchAlgorithmException {
//        RSAUtil.RSAKey rsaKey = RSAUtil.generateKeyPair();
//        System.out.println("=".repeat(20));
//        System.out.println(rsaKey.getPrivateKeyString());
//        System.out.println("=".repeat(20));
//        System.out.println(rsaKey.getPublicKeyString());
//    }
//
//
//}
