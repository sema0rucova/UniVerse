package com.example.universe.ui.course_schedule;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class CourseScheduleViewModel extends ViewModel {

    private final MutableLiveData<List<Course>> coursesLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> selectedDayLiveData = new MutableLiveData<>("Pazartesi");
    private final MediatorLiveData<List<Course>> filteredCoursesLiveData = new MediatorLiveData<>();

    public CourseScheduleViewModel() {
        filteredCoursesLiveData.addSource(coursesLiveData, courses -> filterCourses());
        filteredCoursesLiveData.addSource(selectedDayLiveData, day -> filterCourses());
    }

    private void filterCourses() {
        List<Course> all = coursesLiveData.getValue();
        String selectedDay = selectedDayLiveData.getValue();
        if (all == null || selectedDay == null) return;

        List<Course> filtered = new ArrayList<>();
        for (Course course : all) {
            if (course.getDay().equals(selectedDay)) {
                filtered.add(course);
            }
        }
        filteredCoursesLiveData.setValue(filtered);
    }

    public void addCourse(Course course) {
        List<Course> current = coursesLiveData.getValue();
        if (current != null) {
            current.add(course);
            coursesLiveData.setValue(new ArrayList<>(current)); // Tetiklemek için kopya
        }
    }

    public void setSelectedDay(String day) {
        selectedDayLiveData.setValue(day);
    }

    public LiveData<String> getSelectedDay() {
        return selectedDayLiveData;
    }

    public LiveData<List<Course>> getFilteredCourses() {
        return filteredCoursesLiveData;
    }
}
