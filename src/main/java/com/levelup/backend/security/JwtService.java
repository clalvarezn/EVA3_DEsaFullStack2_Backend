package com.levelup.backend.security;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private final String secret;
    private final long expirationSeconds;

    public JwtService(@Value("${app.jwt.secret:}") String secret,
                      @Value("${app.jwt.expiration-seconds:900}") long expirationSeconds) {
        if (secret == null || secret.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalStateException("JWT_SECRET debe contener al menos 32 bytes.");
        }
        if (expirationSeconds < 60) {
            throw new IllegalStateException("La duración del JWT de acceso debe ser de al menos 60 segundos.");
        }
        this.secret = secret;
        this.expirationSeconds = expirationSeconds;
    }

    public String generar(String subject, String rol) {
        long now = Instant.now().getEpochSecond();
        String header = enc("{\"alg\":\"HS256\",\"typ\":\"JWT\"}");
        String payload = enc("{\"sub\":\"" + escape(subject) + "\",\"role\":\"" + escape(rol) + "\",\"iat\":" + now + ",\"exp\":" + (now + expirationSeconds) + "}");
        String data = header + "." + payload;
        return data + "." + Base64.getUrlEncoder().withoutPadding().encodeToString(sign(data));
    }

    public Claims validar(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return null;
            String data = parts[0] + "." + parts[1];
            byte[] expected = sign(data);
            byte[] actual = Base64.getUrlDecoder().decode(parts[2]);
            if (!java.security.MessageDigest.isEqual(expected, actual)) return null;

            String json = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            String subject = stringField(json, "sub");
            String role = stringField(json, "role");
            String exp = numberField(json, "exp");
            if (subject == null || role == null || exp == null ||
                Long.parseLong(exp) <= Instant.now().getEpochSecond()) return null;
            return new Claims(subject, role);
        } catch (Exception ex) {
            return null;
        }
    }

    private byte[] sign(String value) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            throw new IllegalStateException("No fue posible firmar el token JWT.", ex);
        }
    }

    private String enc(String value) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String stringField(String json, String key) {
        Matcher m = Pattern.compile("\\\"" + key + "\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"").matcher(json);
        return m.find() ? m.group(1) : null;
    }

    private String numberField(String json, String key) {
        Matcher m = Pattern.compile("\\\"" + key + "\\\"\\s*:\\s*(\\d+)").matcher(json);
        return m.find() ? m.group(1) : null;
    }

    public long getExpirationSeconds() { return expirationSeconds; }
    public record Claims(String subject, String role) {}
}
