package com.swykc.psw.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

@Component
public class RSAUtil {

	private static String PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCPqKd5d2yGsdFO0g3tcz6QJofOLKLf/UNZb7KJbituz1KkjEx54/gDG9kzOZ7BKOkYW1Yx3dQJR/2Lw9iPMIFJatrYXe68raUBu71am46aVvgMVIjrTOUf8/KX3Oh3UqKppieXR7z2ET+39SujzMpooSukWs07zUi4Fzu9SDW0KwIDAQAB";
	private static String PRIVATE_KEY = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAI+op3l3bIax0U7SDe1zPpAmh84sot/9Q1lvsoluK27PUqSMTHnj+AMb2TM5nsEo6RhbVjHd1AlH/YvD2I8wgUlq2thd7rytpQG7vVqbjppW+AxUiOtM5R/z8pfc6HdSoqmmJ5dHvPYRP7f1K6PMymihK6RazTvNSLgXO71INbQrAgMBAAECgYBD5ZvF0nZGEPvSi3/OpsW+fp94B+uw/rParOqOfrXjaPRv1el9QIwi+AIHbmfEdm/4tY5/Ag9plY9Vg+ox/uRTU5Tg7NJqEK4fW2NjuJQOAO6iOEKiOtcT78OAuIpUf2IC+WVEUoMM/nh8M4W6qj4aNUzgSvjwG7UoooOJbw6diQJBAJnysewtZS2PO1Nt08mx2Fbc9UQ7WzSoY5WdFuD5XXyXozaDdG2L9ekXDwwQcl9+ZwrNg0guVmRYAd/nOtsfR2kCQQDu49tFBvH9kaT0kUXRH94pvSq8JKGXc5y6T14IGoQUQ9fW7eXzSvgA3zmeuAm3+MvEc63WRdusNsyTRnnmb6BzAkAJU1xX1EAmzGBpo2OK+k0CpgvtgDL8M58ktwllw3VYUM9ARCJPaIUTA6STtINZKY0QaHalbrkpBvPGHnnAQFrRAkAEF+1y8lqFMNC1zCN5IOWqq24nCS2nrbh6zM9cri+jNUJmkW8GSzuSsECJgrfP6jh7pkvNRycrfUjmISgHldQXAkB5LmfquwdX21jc+TVtZgbpoIoz+md0XmAHUuUPeq00dzPXvGDi0THDisauDakNRNLuC2AAwb7SkwmYErDiq62A";

	public static String getPublicKeyStr() {
		return PUBLIC_KEY;
	}

	public static void setPublicKey(String publicKey) {
		PUBLIC_KEY = publicKey;
	}

	public static String getPrivateKeyStr() {
		return PRIVATE_KEY;
	}

	public static void setPrivateKey(String privateKey) {
		PRIVATE_KEY = privateKey;
	}

	@SneakyThrows
	public static RSAPublicKey getPublicKey() {
		byte[] decoded = Base64.decodeBase64(PUBLIC_KEY);
		return (RSAPublicKey) KeyFactory.getInstance("RSA")
				.generatePublic(new X509EncodedKeySpec(decoded));
	}

	@SneakyThrows
	public static RSAPrivateKey getPrivateKey() {
		byte[] decoded = Base64.decodeBase64(PRIVATE_KEY);
		return (RSAPrivateKey) KeyFactory.getInstance("RSA")
				.generatePrivate(new PKCS8EncodedKeySpec(decoded));
	}

	public static RSAKey generateKeyPair() throws NoSuchAlgorithmException {
		KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
		keyPairGen.initialize(1024, new SecureRandom());
		KeyPair keyPair = keyPairGen.generateKeyPair();
		RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
		RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
		String publicKeyString = new String(Base64.encodeBase64(publicKey.getEncoded()));
		String privateKeyString = new String(Base64.encodeBase64(privateKey.getEncoded()));
		return new RSAKey(privateKey, privateKeyString, publicKey, publicKeyString);
	}

	@SneakyThrows
	public static String encrypt(String source) {
		byte[] decoded = Base64.decodeBase64(PUBLIC_KEY);
		RSAPublicKey rsaPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA")
				.generatePublic(new X509EncodedKeySpec(decoded));
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(1, rsaPublicKey);
		return Base64.encodeBase64String(cipher.doFinal(source.getBytes(StandardCharsets.UTF_8)));
	}

	@SneakyThrows
	public static Cipher getCipher() {
		byte[] decoded = Base64.decodeBase64(PRIVATE_KEY);
		RSAPrivateKey rsaPrivateKey = (RSAPrivateKey) KeyFactory.getInstance("RSA")
				.generatePrivate(new PKCS8EncodedKeySpec(decoded));
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(2, rsaPrivateKey);
		return cipher;
	}

	@SneakyThrows
	public static String decrypt(String text) {
		Cipher cipher = getCipher();
		byte[] inputByte = Base64.decodeBase64(text.getBytes(StandardCharsets.UTF_8));
		return new String(cipher.doFinal(inputByte));
	}

	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class RSAKey {

		private RSAPrivateKey privateKey;
		private String privateKeyString;
		private RSAPublicKey publicKey;
		public String publicKeyString;

	}
}
