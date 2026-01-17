package com.setec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.setec.repos.ProductRepo;

@Controller
public class PageController {

//    private final ProductRepo productRepo;
//
//    public PageController(ProductRepo productRepo) {
//        this.productRepo = productRepo;
//    }
//
//    @GetMapping("/")
//    public String home(Model model) {
//        model.addAttribute("products", productRepo.findAll());
//        return "index"; // index.html
//    }
	 @Autowired
	  private ProductRepo productRepo;

	  @GetMapping("/")
	  public String index(Model model) {
	    model.addAttribute("products", productRepo.findAll());
	    return "index"; // templates/index.html
	  }

	  @GetMapping("/products/edit/{id}")
	  public String editPage(@PathVariable("id") Integer id, Model model) {
	    var productOpt = productRepo.findById(id);
	    if (productOpt.isEmpty()) return "redirect:/";
	    model.addAttribute("product", productOpt.get());
	    return "product_edit"; // templates/product_edit.html
	  }
}
