package co.com.crediya.autenticacion.infrastructure.entrypoint.rest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(properties = "spring.r2dbc.url=r2dbc:h2:mem:///pruebas;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE")
class UsuarioControllerTest {

    private static final String URL = "/api/v1/usuarios";

    @Autowired
    private ApplicationContext context;

    private WebTestClient client;

    @BeforeEach
    void setUp() {
        client = WebTestClient.bindToApplicationContext(context).build();
    }

    @Test
    void registraUnUsuarioYDevuelve201() {
        client.post().uri(URL)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(cuerpo("maria@correo.com", "4000000"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isNotEmpty()
                .jsonPath("$.correo_electronico").isEqualTo("maria@correo.com");
    }

    @Test
    void devuelve409SiElCorreoSeRepite() {
        enviar(cuerpo("repetido@correo.com", "1000000")).expectStatus().isCreated();

        enviar(cuerpo("REPETIDO@correo.com", "1000000"))
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("Ya existe un usuario registrado con el correo repetido@correo.com");
    }

    @Test
    void devuelve400ConLaListaDeErrores() {
        String sinNombre = """
                {"nombres": "", "apellidos": "Ruiz", "correo_electronico": "ruiz@correo.com", "salario_base": 99999999}
                """;

        enviar(sinNombre)
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.errores.length()").isEqualTo(2);
    }

    @Test
    void devuelve400SiElSalarioNoEsUnNumero() {
        String salarioTexto = """
                {"nombres": "Pedro", "apellidos": "Ruiz", "correo_electronico": "pedro@correo.com", "salario_base": "mucho"}
                """;

        enviar(salarioTexto)
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.estado").isEqualTo(400);
    }

    @Test
    void devuelve405SiSeUsaOtroMetodo() {
        client.get().uri(URL)
                .exchange()
                .expectStatus().isEqualTo(405)
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("Metodo no permitido para esta ruta");
    }

    private WebTestClient.ResponseSpec enviar(String json) {
        return client.post().uri(URL)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(json)
                .exchange();
    }

    private String cuerpo(String correo, String salario) {
        return """
                {
                  "nombres": "Maria",
                  "apellidos": "Torres",
                  "fecha_nacimiento": "1999-03-02",
                  "direccion": "Calle 30 # 80-12",
                  "telefono": "3012223344",
                  "correo_electronico": "%s",
                  "salario_base": %s
                }
                """.formatted(correo, salario);
    }
}
