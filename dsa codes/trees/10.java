interface Encryptable {
    String encrypt(String data);
    String decrypt(String encryptedData);
}

class AES implements Encryptable {
    public String encrypt(String data) {
        return new StringBuilder(data).reverse().toString();
    }
    public String decrypt(String encryptedData) {
        return new StringBuilder(encryptedData).reverse().toString();
    }
}

class RSA implements Encryptable {
    public String encrypt(String data) {
        return data.toUpperCase();
    }
    public String decrypt(String encryptedData) {
        return encryptedData.toLowerCase();
    }
}

public class Main10 {
    public static void main(String[] args) {
        Encryptable aes = new AES();
        Encryptable rsa = new RSA();
        String data = "hello";
        System.out.println("AES Encrypted: " + aes.encrypt(data));
        System.out.println("AES Decrypted: " + aes.decrypt(aes.encrypt(data)));
        System.out.println("RSA Encrypted: " + rsa.encrypt(data));
        System.out.println("RSA Decrypted: " + rsa.decrypt(rsa.encrypt(data)));
    }
}
