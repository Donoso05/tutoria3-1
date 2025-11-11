package com.example.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.models.TeacherModel;
import com.example.demo.models.response.ResponseModel;
import com.example.demo.repositories.TeacherRepository;

@Service
public class TeacherService {
	
	@Autowired
	TeacherRepository	teacherRepository;
	
	public TeacherModel save(TeacherModel teacherModel) {
		//hacer validacion previa
		return teacherRepository.save(teacherModel);
	}
	
	public List<TeacherModel>	getAll(){
		
		return (List<TeacherModel>) teacherRepository.findAll();
	}
	
	
	public ResponseModel update(TeacherModel teacherModel) {
		try {
			//validar si el docente existe
			if(!existeDocente(teacherModel.getId())) {
				return new ResponseModel(false,"Docente no existe");
			}else {
				//como el docente existe entonces vamos a actualizar
				teacherRepository.save(teacherModel);
				return new ResponseModel(true,"Docente actualizado");
			}
		}catch(Exception ex) {
			return new ResponseModel(false, ex.toString());
		}
		
		
	}
	
	public ResponseModel deleteTeacher(int Id) {
		
		try {
			
			if(!existeDocente(Id)) {
				return new ResponseModel(false,"Docente no existe");
			}else {
				teacherRepository.deleteById(Id);
				return new ResponseModel(true,"Docente eliminado");
			}
		
		}catch(Exception ex){
			return new ResponseModel(false,ex.getMessage());
		}
	}
		
	
	private boolean existeDocente(int Id) {
		return teacherRepository.findById(Id).isEmpty() ? false : true;
	}
	
}
