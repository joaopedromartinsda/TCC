import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtProvider {
    private static final String JWT_SECRET = "segredoSUPERsecreto123456"; // Troque em produção!
    private static final long EXPIRATION = 1000 * 60 * 60 * 2; // 2 horas

    public String generateToken(Usuario usuario) {
        return Jwts.builder()
            .setSubject(usuario.getEmail())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
            .signWith(SignatureAlgorithm.HS512, JWT_SECRET)
            .compact();
    }

    public String getSubject(String token) {
        return Jwts.parser().setSigningKey(JWT_SECRET)
            .parseClaimsJws(token)
            .getBody().getSubject();
    }
}