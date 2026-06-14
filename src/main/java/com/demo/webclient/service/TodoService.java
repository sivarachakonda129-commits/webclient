package com.demo.webclient.service;

import com.demo.webclient.dto.TodoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class TodoService {

    @Autowired
    private WebClient webClient;

    public List<TodoDTO> getAllTodos() {
        return webClient.get()
                .uri("/todos")
                .retrieve()
                .onStatus(HttpStatusCode::is5xxServerError, res -> Mono.error(new RuntimeException("Todos not found!")))
                .bodyToFlux(TodoDTO.class)
                .collectList()
                .timeout(Duration.ofSeconds(5))
                .retryWhen(Retry.backoff(3, Duration.ofSeconds(1)))
                .block();
    }

    public TodoDTO getTodoById(Long id) {
        log.info("Fetching todo: {}", id);
        return webClient.get()
                .uri("/todos/{id}", id)
                .retrieve()
                .bodyToMono(TodoDTO.class)
                .block();
    }

    public TodoDTO createTodo(TodoDTO todoDTO) {
        log.info("Creating todo: {}", todoDTO);
        return webClient.post()
                .uri("/todos")
                .bodyValue(todoDTO)
                .retrieve()
                .bodyToMono(TodoDTO.class)
                .block();
    }
}