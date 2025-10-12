public String autenticarRetornaJWT(String email, String senha) {
    Usuario usuario = usuarioRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));

    if (!BCrypt.checkpw(senha, usuario.getSenha()))
        throw new RuntimeException("Credenciais inválidas");

    // Geração do JWT
    return jwtProvider.generateToken(usuario);
}