package pl.erneo97.git_communicator.Factory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;
import pl.erneo97.git_communicator.client.GithubClient;
import pl.erneo97.git_communicator.model.GithubRepository;

@Component
@Slf4j
public class GithubClientFallbackFactory implements FallbackFactory<GithubClient> {
    @Override
    public GithubClient create(Throwable cause) {
        log.error("GithubClient isn't response {}", cause.getMessage());
        return new GithubClient() {
            @Override
            public GithubRepository getRepository(String owner, String repo) {
                log.info("[Fallback] GithubClient getRepository");
                throw new RuntimeException("GithubClient getRepository - is not reachable");
            }
        };
    }
}
