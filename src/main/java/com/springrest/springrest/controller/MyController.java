package com.springrest.springrest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.HttpStatus;
import com.springrest.springrest.entities.Courses;
import com.springrest.springrest.services.CourseService;

@RestController
public class MyController {
	
	@Autowired
	private CourseService courseService;

	@GetMapping("/home")
	public String home() {
		return "Welcome to Courses Application";
	}
	
	// Get the Courses
	@GetMapping("/courses")
	public List<Courses> getCourses(){
		return this.courseService.getCourses();
	}

	@GetMapping("/courses/{courseId}")
	public Courses getCourse(@PathVariable long courseId)
	{
		return this.courseService.getCourse(courseId);
	}
	
	@PostMapping("/courses")
	public Courses addCourse(@RequestBody Courses course) {
		return this.courseService.addCourse(course);
	}
	
	@PutMapping("/courses/update/{courseId}")
	public ResponseEntity<Courses> updateCourse(@PathVariable long courseId, @RequestBody Courses course) {
		try {
			course.setId(courseId); // Ensure the course ID is set correctly
			Courses updatedCourse = courseService.updateCourse(course);	
			return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * @DeleteMapping("/courses/delete/{courseId}") public List<Courses>
	 * deleteCourse(@PathVariable long courseId) { List<Courses> a = null; try { a =
	 * courseService.deleteCourse(courseId); } catch (Exception e) {
	 * e.printStackTrace(); } return a; }
	 */
	
	@DeleteMapping("/courses/delete/{courseId}")
	public ResponseEntity<HttpStatus> deleteCourse2(@PathVariable String courseId) {
		// List<Courses> a = null;
		try {
			// a = courseService.deleteCourse(courseId);
			this.courseService.deleteCourse(Long.parseLong(courseId));
			return new ResponseEntity<>(HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
