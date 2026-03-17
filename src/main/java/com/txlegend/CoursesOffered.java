package com.txlegend;

import java.util.List;

public class CoursesOffered {
    private List<String> foundationCourses;
    private List<String> undergradCourses;
    private List<String> honoursCourses;

    public CoursesOffered(List<String> foundationCourses, List<String> undergradCourses, List<String> honoursCourses) {
        this.foundationCourses = foundationCourses;
        this.undergradCourses = undergradCourses;
        this.honoursCourses = honoursCourses;
    }

    public List<String> getFoundationCourses() {
        return foundationCourses;
    }
    public void setFoundationCourses(List<String> foundationCourses) {
        this.foundationCourses = foundationCourses;
    }
    public List<String> getUndergradCourses() {
        return undergradCourses;
    }
    public void setUndergradCourses(List<String> undergradCourses) {
        this.undergradCourses = undergradCourses;
    }
    public List<String> getHonoursCourses() {
        return honoursCourses;
    }
    public void setHonoursCourses(List<String> honoursCourses) {
        this.honoursCourses = honoursCourses;
    }
}