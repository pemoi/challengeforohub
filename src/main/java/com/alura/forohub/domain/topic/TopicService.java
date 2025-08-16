package com.alura.forohub.domain.topic;

import com.alura.forohub.api.dto.TopicCreateRequest;
import com.alura.forohub.api.dto.TopicResponse;
import com.alura.forohub.api.dto.TopicUpdateRequest;
import com.alura.forohub.domain.course.Course;
import com.alura.forohub.domain.course.CourseRepository;
import com.alura.forohub.domain.user.User;
import com.alura.forohub.domain.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {

  private final TopicRepository topicRepository;
  private final UserRepository userRepository;
  private final CourseRepository courseRepository;

  public TopicService(TopicRepository topicRepository, UserRepository userRepository, CourseRepository courseRepository) {
    this.topicRepository = topicRepository;
    this.userRepository = userRepository;
    this.courseRepository = courseRepository;
  }

  public Page<TopicResponse> list(Pageable pageable) {
    return topicRepository.findByDeletedFalse(pageable).map(this::toDto);
  }

  public TopicResponse get(Long id) {
    Topic t = topicRepository.findById(id).orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    if (t.isDeleted()) throw new RuntimeException("Tópico eliminado");
    return toDto(t);
  }

  @Transactional
  public TopicResponse create(TopicCreateRequest req) {
    User user = userRepository.findById(req.idUsuario()).orElseThrow(() -> new RuntimeException("Usuario no existe"));
    Course course = courseRepository.findByName(req.nombreCurso()).orElseGet(() -> {
      Course c = Course.builder().name(req.nombreCurso()).category("General").build();
      return courseRepository.save(c);
    });
    Topic t = Topic.builder()
        .title(req.titulo())
        .message(req.mensaje())
        .author(user)
        .course(course)
        .build();
    topicRepository.save(t);
    return toDto(t);
  }

  @Transactional
  public TopicResponse update(Long id, TopicUpdateRequest req) {
    Topic t = topicRepository.findById(id).orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    if (t.isDeleted()) throw new RuntimeException("Tópico eliminado");
    if (req.titulo() != null && !req.titulo().isBlank()) t.setTitle(req.titulo());
    if (req.mensaje() != null && !req.mensaje().isBlank()) t.setMessage(req.mensaje());
    if (req.status() != null && !req.status().isBlank()) t.setStatus(TopicStatus.valueOf(req.status().toUpperCase()));
    if (req.nombreCurso() != null && !req.nombreCurso().isBlank()) {
      Course c = courseRepository.findByName(req.nombreCurso()).orElseGet(() -> courseRepository.save(Course.builder().name(req.nombreCurso()).category("General").build()));
      t.setCourse(c);
    }
    return toDto(t);
  }

  @Transactional
  public void delete(Long id) {
    Topic t = topicRepository.findById(id).orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    t.setDeleted(true);
  }

  private TopicResponse toDto(Topic t) {
    return new TopicResponse(
        t.getId(),
        t.getTitle(),
        t.getMessage(),
        t.getCreatedAt(),
        t.getStatus().name(),
        t.getAuthor().getId(),
        t.getAuthor().getName(),
        t.getAuthor().getEmail(),
        t.getCourse().getId(),
        t.getCourse().getName()
    );
  }
}
