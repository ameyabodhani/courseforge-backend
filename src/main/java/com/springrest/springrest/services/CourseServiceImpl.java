package com.springrest.springrest.services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springrest.springrest.dao.CourseDao;
import com.springrest.springrest.entities.Courses;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseDao courseDao;
	// List<Courses> list;

	public CourseServiceImpl() {
		/*
		 * list = new ArrayList<>(); 
		 * list.add(new Courses(1, "Java Core Course", "Basics of Java")); 
		 * list.add(new Courses(2, "Spring", "Creating new Spring Boot App"));
		 * list.add(new Courses(3, "Spring 2", "Creating advanced Spring App"));
		 */
	}

	@Override
	public List<Courses> getCourses() {
		// return list;
		return courseDao.findAll();
	}

	@Override
	public Courses getCourse(long courseId) {
		/*
		 * Courses c = null; for (Courses course : list) { if (course.getId() ==
		 * courseId) { c = course; } }
		 * return c;
		 */
		return courseDao.getReferenceById(courseId);
		
	}

	@Override
	public Courses addCourse(Courses course) {
		/*
		 * list.add(course); return course;
		 */
		return courseDao.save(course);
	}
	
	@Override
	public Courses updateCourse(Courses course) {
		/*
		 * long courseId = course.getId(); for (int i = 0; i < list.size(); i++) { if
		 * (list.get(i).getId() == courseId) { list.set(i, course); } } return course;
		 */
		return courseDao.save(course);
	}
	
	@Override
	public List<Courses> deleteCourse(long courseId) {
		try {
			/*for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getId() == courseId) {
					list.remove(i);
				}
			}*/
			//list=this.list.stream().filter(e->e.getId()!=courseId).collect(Collectors.toList())
			Courses entity = courseDao.getOne(courseId);
			courseDao.delete(entity);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// return list;
		return null;
	}

}
