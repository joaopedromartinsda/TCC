@PostMapping("/login")
public ResponseEntity<?> autenticar(@RequestBody LoginDTO dto) {
    String token = usuarioService.autenticarRetornaJWT(dto.getEmail(), dto.getSenha());
    return ResponseEntity.ok(new JwtResponse(token));
}

public static class LoginDTO {
    private String email;
    private String senha;
    // Getters e setters
}

public static class JwtResponse {
    private String token;
    public JwtResponse(String token) { this.token = token; }
    public String getToken() { return token; }
}