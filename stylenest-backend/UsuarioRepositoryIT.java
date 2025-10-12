@SpringBootTest
@Testcontainers
public class UsuarioRepositoryIT {

  @Container
  public static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
          .withDatabaseName("stylenest")
          .withUsername("stylenest_user")
          .withPassword("senhaSegura");

  @DynamicPropertySource
  static void configureProperties(DynamicPropertyRegistry registry) {
      registry.add("spring.datasource.url", postgres::getJdbcUrl);
      registry.add("spring.datasource.username", postgres::getUsername);
      registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired
  private UsuarioRepository usuarioRepository;

  @Test
  void testPersistencia() {
      Usuario u = new Usuario("Camila", "camila@example.com", "hash");
      usuarioRepository.save(u);
      assertNotNull(u.getId());
  }
}