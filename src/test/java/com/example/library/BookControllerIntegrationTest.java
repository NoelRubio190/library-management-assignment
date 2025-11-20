package com.example.library;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BookControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author author;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        author = authorRepository.save(new Author("Test Author"));
    }

    @Test
    void createAndGetBook() {
        String url = "http://localhost:" + port + "/api/books";
        Map<String, Object> req = Map.of("title", "My Book", "authorId", author.getId());

        ResponseEntity<Map> response = restTemplate.postForEntity(url, req, Map.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Map body = response.getBody();
        assertThat(body.get("title")).isEqualTo("My Book");

        Integer id = (Integer) body.get("id");
        ResponseEntity<Map> getResp = restTemplate.getForEntity(url + "/" + id, Map.class);
        assertThat(getResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResp.getBody().get("title")).isEqualTo("My Book");
    }

    @Test
    void listBooksByAuthor_empty() {
        String url = "http://localhost:" + port + "/api/books/by-author/" + author.getId();
        ResponseEntity<Object[]> resp = restTemplate.getForEntity(url, Object[].class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).isEmpty();
    }

    @Test
    void getBook_notFound() {
        String url = "http://localhost:" + port + "/api/books/9999"; // non-existing ID
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void createBook_invalidAuthor() {
        String url = "http://localhost:" + port + "/api/books";
        Map<String, Object> req = Map.of("title", "Invalid Author Book", "authorId", 9999);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, req, Map.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody().get("error")).asString().contains("Author not found");
    }

    @Test
    void createAuthor() {
        String url = "http://localhost:" + port + "/api/authors";
        Map<String, Object> req = Map.of("name", "J.K. Rowling");

        ResponseEntity<Map> response = restTemplate.postForEntity(url, req, Map.class);

        // Verify response
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK); // or CREATED if your controller returns 201
        Map body = response.getBody();
        assertThat(body.get("name")).isEqualTo("J.K. Rowling");
        assertThat(body.get("id")).isNotNull();

        // Verify it is actually stored in the DB
        Long id = ((Number) body.get("id")).longValue();
        assertThat(authorRepository.findById(id)).isPresent();
    }

}
