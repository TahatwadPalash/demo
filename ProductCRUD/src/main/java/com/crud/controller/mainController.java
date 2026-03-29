package com.crud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.crud.entity.Product;
import com.crud.repo.ProductRepository;

@RestController
public class mainController {

	@Autowired
	public ProductRepository prouctRepository;

	@RequestMapping("/view")
	@ResponseBody
	public String view() {
		System.out.println("Inside View");
		return "This is my view";

	}

	@GetMapping("/ProductList")
	public List<Product> GetProductList() {
		System.out.println("Get Producttttttttt listt");
		List<Product> ProductList = this.prouctRepository.findAll();
		System.out.println("Get Producttttttttt listttttttttt");

		return ProductList;

	}

	@RequestMapping(value = "/GetProduct/{id}", method = RequestMethod.GET)
	public Product GetProduct(@PathVariable Long id) {
		System.out.println("Get Product");
		Product product = this.prouctRepository.findById(id).get();
		System.out.println("Get Producttttttttt");
		return product;

	}

	@PostMapping("/AddProduct")
	public Product addProuct(@RequestBody Product product) {
		Product pro = prouctRepository.save(product);
		return pro;

	}

	@DeleteMapping("/DeleteProduct/{id}")
	public void DeleteProduct(@PathVariable Long id) {
		Product product = this.prouctRepository.findById(id).get();
		this.prouctRepository.delete(product);

	}

	@PutMapping("/EditProduct/{id}")
	public void EditProduct(@PathVariable Long id) {
		Product product = this.prouctRepository.findById(id).get();
		this.prouctRepository.save(product);
	}

}
