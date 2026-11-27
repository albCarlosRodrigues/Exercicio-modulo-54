package br.com.ebac.usuarios;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:usuarios_test")
@AutoConfigureMockMvc
class UserIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    void retornaDadosDoUsuarioSalvoNoH2() throws Exception {
        User user = userRepository.save(new User("Beatriz", "beatriz@example.com"));

        mockMvc.perform(get("/users/{id}", user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(user.getId().intValue()))
                .andExpect(jsonPath("$.name").value("Beatriz"))
                .andExpect(jsonPath("$.email").value("beatriz@example.com"));
    }

    @Test
    void retorna404QuandoUsuarioNaoExiste() throws Exception {
        mockMvc.perform(get("/users/{id}", -1L))
                .andExpect(status().isNotFound());
    }
}
