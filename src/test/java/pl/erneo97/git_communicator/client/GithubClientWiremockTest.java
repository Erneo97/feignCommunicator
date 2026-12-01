package pl.erneo97.git_communicator.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;
import pl.erneo97.git_communicator.model.GithubRepository;

import java.time.LocalDateTime;
import java.time.Month;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@EnableWireMock(@ConfigureWireMock(baseUrlProperties = "github.api.url"))
class GithubClientWiremockTest {

    @InjectWireMock
    WireMockServer wireMockServer;

    @Autowired
    private GithubClient githubClient;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule()).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private final LocalDateTime now = LocalDateTime.of(2018, Month.APRIL, 1, 12, 20);

    @Test
    void getRepository_whenGetRepository_thenReturnsRepository() throws Exception {
        // given
        String repoName = "testRepo";
        String owner = "testOwner";
        String fullName = owner + "/" + repoName;
        String path = "/repos/" + fullName;

        GithubRepository repository = GithubRepository.builder()
                .fullName(fullName)
                .description(null)
                .stars(2)
                .createdAt(now).build();
        wireMockServer.stubFor(get(path)
                .willReturn(okJson(objectMapper.writeValueAsString(repository))));

        // when

        GithubRepository result = githubClient.getRepository(owner, repoName);

        // then
        assertThat(result.fullName().equals(fullName));
        assertThat(result.stars()).isEqualTo(2);
        assertThat(result.createdAt()).isEqualTo(now);
        verify(getRequestedFor(urlPathEqualTo(path)));
    }

}