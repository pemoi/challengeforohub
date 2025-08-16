package com.alura.forohub.api;

import com.alura.forohub.api.dto.TopicCreateRequest;
import com.alura.forohub.api.dto.TopicResponse;
import com.alura.forohub.api.dto.TopicUpdateRequest;
import com.alura.forohub.domain.topic.TopicService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicController {

  private final TopicService service;

  public TopicController(TopicService service) {
    this.service = service;
  }

  @GetMapping
  public ResponseEntity<Page<TopicResponse>> list(Pageable pageable) {
    return ResponseEntity.ok(service.list(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<TopicResponse> get(@PathVariable Long id) {
    return ResponseEntity.ok(service.get(id));
  }

  @PostMapping
  public ResponseEntity<TopicResponse> create(@Valid @RequestBody TopicCreateRequest req) {
    TopicResponse resp = service.create(req);
    return ResponseEntity.status(201).body(resp);
  }

  @PutMapping("/{id}")
  public ResponseEntity<TopicResponse> update(@PathVariable Long id, @RequestBody TopicUpdateRequest req) {
    return ResponseEntity.ok(service.update(id, req));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.ok().build();
  }
}
