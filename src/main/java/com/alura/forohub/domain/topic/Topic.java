package com.alura.forohub.domain.topic;

import com.alura.forohub.domain.course.Course;
import com.alura.forohub.domain.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topics")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Topic {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String message;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @Enumerated(EnumType.STRING)
  private TopicStatus status;

  @ManyToOne(optional = false)
  @JoinColumn(name = "author_id")
  private User author;

  @ManyToOne(optional = false)
  @JoinColumn(name = "course_id")
  private Course course;

  @Column(nullable = false)
  private boolean deleted = false;

  @PrePersist
  public void pre() {
    if (createdAt == null) createdAt = LocalDateTime.now();
    if (status == null) status = TopicStatus.OPEN;
  }
}
