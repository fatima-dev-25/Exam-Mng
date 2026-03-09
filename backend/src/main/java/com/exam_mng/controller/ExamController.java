package com.exam_mng.controller;

import com.exam_mng.entity.Exam;
import com.exam_mng.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exams")
@CrossOrigin
public class ExamController {

    @Autowired
    private ExamService service;

    @PostMapping
    public Exam addExam(@RequestBody Exam exam){
        return service.saveExam(exam);
    }

    @GetMapping
    public List<Exam> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable Long id){
        service.deleteExam(id);
    }

    @GetMapping("/subject/{name}")
    public List<Exam> search(@PathVariable String name){
        return service.searchBySubject(name);
    }

    @GetMapping("/status/{status}")
    public List<Exam> filter(@PathVariable String status){
        return service.filterByStatus(status);
    }
}