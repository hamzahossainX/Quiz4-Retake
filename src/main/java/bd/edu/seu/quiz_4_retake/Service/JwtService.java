package bd.edu.seu.quiz_4_retake.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {


    private final String SECRET_STRING = "fadfjal_adksf_dkfjalsdk_dkfjasdklfjakl_dlskfjakl_kldfjaklsdjf_lkdfjalksd";


    private final SecretKey secretKey = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));


    public String generateToken(String username) {


        Map<String, String> claims = new HashMap<>();
        claims.put("role", "ADMIN");


        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                .signWith(secretKey)
                .compact();
    }


    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    public String getUsername(String token) {

        return parseToken(token).getSubject();
    }


    public String getRole(String token) {

        return parseToken(token).get("role", String.class);
    }
}