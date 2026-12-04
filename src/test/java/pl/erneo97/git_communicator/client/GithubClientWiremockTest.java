package pl.erneo97.git_communicator.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.tomakehurst.wiremock.WireMockServer;
import feign.FeignException;
import org.junit.jupiter.api.AfterEach;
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
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@EnableWireMock(@ConfigureWireMock(
        name = "github",
        filesUnderClasspath = "wiremock/github",
        baseUrlProperties = "github.api.url"))
class GithubClientWiremockTest {
    private static final int MAX_ATTEMPTS = 3;

    @InjectWireMock("github")
    WireMockServer wireMockServer;

    @Autowired
    private GithubClient githubClient;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule()).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private final LocalDateTime now = LocalDateTime.of(2018, Month.APRIL, 1, 12, 20);

    private final String repoName = "testRepo";
    private final String owner = "testOwner";
    private final String fullName = owner + "/" + repoName;
    private final String path = "/repos/" + fullName;

    @AfterEach
    void resetWireMock() {
        wireMockServer.resetRequests();
        wireMockServer.resetScenarios();
    }

    @Test
    void getRepository_whenGetRepository_thenReturnsRepository() throws Exception {
        // given
        setScenarioState("repo", "happy");

        // when
        GithubRepository result = githubClient.getRepository(owner, repoName);

        // then
        assertThat(result.fullName().equals(fullName));
        assertThat(result.stars()).isEqualTo(2);
        assertThat(result.createdAt()).isEqualTo(now);
        verify(getRequestedFor(urlPathEqualTo(path)));
    }

    @Test
    void getRepository_whenFirstAttemptFails5xx_thenRetriesAndReturnsRepository() throws Exception {
        // given
        setScenarioState("repo", "retry");

        // when
        GithubRepository result = githubClient.getRepository(owner, repoName);

        // then
        assertThat(result.fullName()).isEqualTo(fullName);
        verify(2, getRequestedFor(urlPathEqualTo(path)));
    }

    @Test
    void getRepository_whenNotFound_thenDoesNotRetry() {
        // given
        setScenarioState("repo", "not_found");

        // when + then
        assertThatThrownBy(() -> githubClient.getRepository(owner, repoName))
                .isInstanceOf(FeignException.NotFound.class);
        verify(1, getRequestedFor(urlPathEqualTo(path)));
    }

    @Test
    void getRepository_whenServiceDown_thenReturnsFallback() {
        // given
        setScenarioState("repo", "down");

        // when + then
        assertThatThrownBy(() -> githubClient.getRepository(owner, repoName))
                .isInstanceOf(RuntimeException.class);
    }
}