package mis.unilak.mis_individual_assignment.service;

import mis.unilak.mis_individual_assignment.entity.Course;

import java.util.List;

public interface CourseService {
    Course createCourse(Course course);
    Course getCourseById(int id);
    List<Course> getApackage mis.unilak.mis_individual_assignment.service;

import mis.unilak.mis_individual_assignment.entity.Course;

import java.util.List;

public interface CourseService {
    Course createCourse(Course course);
    Course getCourseById(int id);
    List<Course> getAllCourses();
    void deleteCourseById(int id);
}
