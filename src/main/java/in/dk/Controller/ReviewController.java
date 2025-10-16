package in.dk.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final WebClient client;

    public ReviewController(WebClient.Builder builder) {
        this.client = builder.baseUrl("https://www.googleapis.com/books/v1/volumes").build();
    }

    @GetMapping("/{title}")
    public Mono<String> getReviews(@PathVariable String title) {
        return client.get()
                .uri(uriBuilder -> uriBuilder.queryParam("q", title).build())
                .retrieve()
                .bodyToMono(String.class);
    }
}
