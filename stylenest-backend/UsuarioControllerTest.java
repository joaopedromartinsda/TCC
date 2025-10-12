@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {
  @Autowired
  private MockMvc mvc;

  @MockBean
  private UsuarioService usuarioService;

  @Test
  void testCadastroUsuarioComSucesso() throws Exception {
      UsuarioCadastroDTO dto = new UsuarioCadastroDTO("Maria", "maria@example.com", "senha123");
      mvc.perform(post("/api/usuarios")
          .contentType(MediaType.APPLICATION_JSON)
          .content(asJsonString(dto)))
          .andExpect(status().isCreated());
  }
}