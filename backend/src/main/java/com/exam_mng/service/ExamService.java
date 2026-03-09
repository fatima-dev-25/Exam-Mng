package com.exam_mng.service;

import com.exam_mng.entity.Exam;
import com.exam_mng.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {

    @Autowired
    private ExamRepository repo;

    public Exam saveExam(Exam exam){
        return repo.save(exam);
    }

    public List<Exam> getAll(){
        return repo.findAll();
    }

    public void deleteExam(Long id){
        repo.deleteById(id);
    }

    public List<Exam> searchBySubject(String subject){
        return repo.findBySubjectName(subject);
    }

    public List<Exam> filterByStatus(String status){
        return repo.findByExamStatus(status);
    }
}