package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Exam;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ExamService {

    ArrayList<Exam> exams = new ArrayList<>();

    // ---------- CRUD ----------

    public ArrayList<Exam> getExams() {
        return exams;
    }

    public void addExam(Exam exam) {
        exams.add(exam);
    }

    public boolean updateExam(String id, Exam exam) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.set(i, exam);
                return true;
            }
        }
        return false;
    }

    public boolean deleteExam(String id) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.remove(i);
                return true;
            }
        }
        return false;
    }

    // ---------- Logic endpoints ----------

    // 1) get exams of a course
    public ArrayList<Exam> getByCourse(String courseName) {
        ArrayList<Exam> result = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getCourseName().equalsIgnoreCase(courseName)) {
                result.add(e);
            }
        }
        return result;
    }

    // 2) publish exam
    public boolean publishExam(String id) {
        for (Exam e : exams) {
            if (e.getId().equals(id)) {
                e.setStatus("published");
                return true;
            }
        }
        return false;
    }

    // 3) close exam
    public boolean closeExam(String id) {
        for (Exam e : exams) {
            if (e.getId().equals(id)) {
                e.setStatus("closed");
                return true;
            }
        }
        return false;
    }

    // 4) check if a score passes the exam
    public String checkResult(String id, int score) {
        for (Exam e : exams) {
            if (e.getId().equals(id)) {
                if (score >= e.getPassingMarks()) {
                    return "pass";
                }
                return "fail";
            }
        }
        return null;
    }
}