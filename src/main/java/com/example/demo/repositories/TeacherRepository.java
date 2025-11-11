package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.TeacherModel;

@Repository
public interface TeacherRepository extends CrudRepository<TeacherModel,Integer> {
	//consultas personalizadas
}
