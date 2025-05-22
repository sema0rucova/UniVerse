package com.example.universe.ui.exam_schedule;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExamScheduleViewModel extends ViewModel {

    private final MutableLiveData<List<Exam>> examList = new MutableLiveData<>();
    private DatabaseReference examsRef;
    private String userId;

    public ExamScheduleViewModel() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            userId = user.getUid();
            examsRef = FirebaseDatabase.getInstance().getReference("Exams").child(userId);
            loadExamsFromFirebase();
        } else {
            examList.setValue(new ArrayList<>());
        }
    }

    public LiveData<List<Exam>> getExamList() {
        return examList;
    }

    public void addExam(Exam exam) {
        if (examsRef != null) {
            String examId = examsRef.push().getKey();
            if (examId != null) {
                examsRef.child(examId).setValue(exam)
                        .addOnSuccessListener(aVoid -> {
                            // Başarıyla eklendi, loadExams çağrılmasına gerek yok çünkü ValueEventListener tetiklenecek
                        })
                        .addOnFailureListener(e -> {
                            e.printStackTrace();
                        });
            }
        }
    }

    private void loadExamsFromFirebase() {
        examsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<Exam> exams = new ArrayList<>();
                for (DataSnapshot examSnapshot : snapshot.getChildren()) {
                    Exam exam = examSnapshot.getValue(Exam.class);
                    if (exam != null) {
                        exams.add(exam);
                    }
                }
                Collections.sort(exams);
                examList.postValue(exams);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                examList.postValue(new ArrayList<>());
            }
        });
    }
}
