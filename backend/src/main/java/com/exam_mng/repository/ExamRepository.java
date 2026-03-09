package com.exam_mng.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exam_mng.entity.Exam;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam,Long> {

    List<Exam> findBySubjectName(String subjectName);

    List<Exam> findByExamStatus(String examStatus);

}