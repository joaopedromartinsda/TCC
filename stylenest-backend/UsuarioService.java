@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public void cadastrar(UsuarioCadastroDTO dto) {
        if(usuarioRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("E-mail já cadastrado!");

        String senhaHash = BCrypt.hashpw(dto.getSenha(), BCrypt.gensalt());
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(senhaHash);
        usuarioRepository.save(usuario);
    }
}