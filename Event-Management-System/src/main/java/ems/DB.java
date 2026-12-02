package ems;
import java.sql.*;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
final class DB {
 static Connection connect() throws SQLException { return DriverManager.getConnection(System.getenv().getOrDefault("EMS_DB_URL","jdbc:mysql://localhost:3306/event_management"),System.getenv().getOrDefault("EMS_DB_USER","root"),System.getenv().getOrDefault("EMS_DB_PASSWORD","")); }
 static String hash(String password) throws Exception {byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);return Base64.getEncoder().encodeToString(salt)+":"+derive(password,salt);}
 static String derive(String password, byte[] salt) throws Exception {return Base64.getEncoder().encodeToString(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(password.toCharArray(),salt,210000,256)).getEncoded());}
 static boolean verify(String password,String stored) throws Exception {String[] p=stored.split(":");return java.security.MessageDigest.isEqual(p[1].getBytes(java.nio.charset.StandardCharsets.UTF_8),derive(password,Base64.getDecoder().decode(p[0])).getBytes(java.nio.charset.StandardCharsets.UTF_8));}
}
