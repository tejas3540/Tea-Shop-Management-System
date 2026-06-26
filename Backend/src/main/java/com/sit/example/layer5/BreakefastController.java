	package com.sit.example.layer5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sit.example.layer4.BreakefastService;
import com.sit.example.layer4.JuiceAlreadyExistsException;
import com.sit.example.layer4.TeaAlreadyExistsException;
import com.sit.example.layer5.TeaNotFoundException;

import java.util.*;

import com.sit.example.layer2.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/breakfast")
public class BreakefastController {
	public BreakefastController() {
	System.err.println("BreakefastController()..clone()..");
}
	@Autowired
	BreakefastService breakefastservice;
	
	
	@GetMapping("/getAllteas")
	public List<Tea> getAllTeasFromService()
	{
		return breakefastservice.selectAllTeas();
	}
	//http://localhost:8090/breakfast/addTea
	@PostMapping("/addTea") 
	public ResponseEntity<?>  createNewJuice(@RequestBody Tea tea) {
		Tea newTea = null;
		try {
			newTea = breakefastservice.insertTea(tea);
		}
		catch(TeaAlreadyExistsException e) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());

		}
        return ResponseEntity.status(HttpStatus.CREATED).body(newTea);
		

	}
	
		
		@PutMapping("/updateTea") 
		public ResponseEntity<?>  modifyExistingTea(@RequestBody Tea teaToModify) { // CONTROLLER LAYER
			Tea modifiedTea = null;
			try {			modifiedTea = breakefastservice.updateTea(teaToModify);	}
			catch(TeaNotFoundException e) {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
			}
	        return ResponseEntity.status(HttpStatus.CREATED).body(modifiedTea);
		}
		
		//http://localhost:8090/breakfast/deleteTea/5
		@DeleteMapping("/deleteTea/{id}")
		public ResponseEntity<?> deleteExistingTea(@PathVariable("id") int id){ // CONTROLLER LAYER
					Tea deletedTea = null;
					try {			deletedTea = breakefastservice.deleteTea(id);	}
					catch(TeaNotFoundException e) {
				        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
					}
			        return ResponseEntity.status(HttpStatus.CREATED).body(deletedTea);
				}
		
		
		//http://localhost:8090/breakfast/getTea/2
				@GetMapping("/getTea/{id}") 
				public ResponseEntity<?>  findAnExistingTea(@PathVariable("id") int id) { // CONTROLLER LAYER
					Tea teaFound = null;
					try {			teaFound = breakefastservice.findATea(id);	}
					catch(TeaNotFoundException e) {
				        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
					}
			        return ResponseEntity.status(HttpStatus.CREATED).body(teaFound);
				}
			/*	//.......................Juice Controller................................
				@GetMapping("/getAlljuice")
				public List<Juice> getAllJuiceFromService()
				{
					return breakefastservice.selectAllJuice();
				}
				
				*/
}
