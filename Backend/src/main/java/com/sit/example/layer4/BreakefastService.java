package com.sit.example.layer4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sit.example.layer2.Juice;
import com.sit.example.layer2.Tea;
import com.sit.example.layer3.JuiceRepository;
import com.sit.example.layer3.TeaRepository;
import com.sit.example.layer5.TeaNotFoundException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
public class BreakefastService {
	@Autowired
	TeaRepository teaRepo;
	@Autowired
	JuiceRepository juiceRepo;
	public BreakefastService() {
		 System.out.println("BreakfastService()...");
	}
	public List<Tea> selectAllTeas(){
		List<Tea>teaList = new ArrayList<Tea>();
		
		Iterable<Tea> iterable = teaRepo.findAll();//Select * from tea_info;
		
		Iterator<Tea> iterator = iterable.iterator();
		while(iterator.hasNext()) {
			Tea theTea= iterator.next();
			teaList.add(theTea);
			
		}
		return teaList;
	}
	
	public Tea insertTea(Tea newTea) {
		Optional<Tea> teaFoundBox =
				teaRepo.findById(newTea.getTeaId());
		if(teaFoundBox.isPresent()) {
			throw new TeaAlreadyExistsException("Tea already present");
		}
		else {
			teaRepo.save(newTea);
		}
		return newTea;
	}
	public Tea updateTea(Tea existingTea) { // SERIVCE LAYER
		Optional<Tea> teaFoundBox =
				teaRepo.findById(existingTea.getTeaId());
		if(teaFoundBox.isPresent()) {
			teaRepo.save(existingTea);
		}
		else {
			throw new TeaNotFoundException("This tea doesnot exists");
		}
		return existingTea;
	}
	
	public Tea deleteTea(int id) { // SERIVCE LAYER
		Optional<Tea> teaFoundBox =
				teaRepo.findById(id);
		
		if(teaFoundBox.isPresent()) {
			teaRepo.deleteById(id);
		}
		else {
			throw new TeaNotFoundException("Tea not found with this id "+id);
		}
		return teaFoundBox.get();
	}
	
	public Tea findATea(int teaId) { // SERIVCE LAYER
		Optional<Tea> teaFoundBox =
				teaRepo.findById(teaId);
		if(!teaFoundBox.isPresent()) {
			throw new TeaNotFoundException("Tea does not exists "+teaId);
		}
		return teaFoundBox.get();
	}
	/* //.....................Juice.....................
	public List<Juice> selectAllJuice(){
		List<Juice>juiceList = new ArrayList<Juice>();
		
		Iterable<Juice> iterable = juiceRepo.findAll();//Select * from juice_info;
		
		Iterator<Juice> iterator = iterable.iterator();
		while(iterator.hasNext()) {
			Juice theJuice= iterator.next();
			juiceList.add(theJuice);
	}
		return juiceList;
		
}
	public Juice insertjuice(Juice newJuice) {
		Optional<Juice> juiceFoundBox =
				juiceRepo.findById(newJuice.getJuiceId());
		if(juiceFoundBox.isPresent()) {
			throw new JuiceAlreadyExistsException("Juice already present");
		}
		else {
			juiceRepo.save(newJuice);
		}
		return newJuice;
	}*/
	
}
