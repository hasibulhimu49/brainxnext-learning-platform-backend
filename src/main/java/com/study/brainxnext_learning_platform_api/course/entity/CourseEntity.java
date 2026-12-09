package com.study.brainxnext_learning_platform_api.course.entity;


import com.study.brainxnext_learning_platform_api.enums.CourseLanguage;
import com.study.brainxnext_learning_platform_api.enums.CourseLevel;
import com.study.brainxnext_learning_platform_api.enums.CoursePriceType;
import com.study.brainxnext_learning_platform_api.enums.CourseTrack;
import jakarta.persistence.*;

@Entity(name = "course_entity")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseTitle;

    private String courseDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CourseTrack track;

    @Enumerated(EnumType.STRING)
    private CourseLevel level;

    @Enumerated(EnumType.STRING)
    public CourseLanguage language;

    private CoursePriceType priceType;

    private Integer price;

    private Integer discount;

    private String thumbnailURL;
}
