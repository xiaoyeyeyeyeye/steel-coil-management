package org.example.service;
import org.example.util.AesCrypto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CryptoService {
    @Value("${security.crypto.aesSecret}")
    private String aesSecret;
    @Value("${security.crypto.aesIv}")
    private String aesIv;

    public String encryptPassword(String raw){ return AesCrypto.encrypt(raw, aesSecret, aesIv); }
    public String decryptPassword(String enc){ return AesCrypto.decrypt(enc, aesSecret, aesIv); }
}
