package ra.app.product.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.app.product.model.entity.Spacecraft;
import ra.app.product.service.SpacecraftService;

@Controller
@RequestMapping({"/spacecrafts","/"})
public class SpacecraftController {
	@Autowired
	private SpacecraftService service;
	@GetMapping("/init")
	public String init(Model model){
		service.initData();
		return "redirect:/";
	}
	@GetMapping("/")
	public String list(@RequestParam(defaultValue = "0") int page,
	                   @RequestParam(required = false)String keyword,
                       Model model
	) {
		Page<Spacecraft> list;
		if(keyword!=null &&  !keyword.isEmpty()){
			list=service.search(keyword,page);
			model.addAttribute("keyword",keyword);
		} else {
			list = service.getAll(page);
		}
		model.addAttribute("list",list);
		return "list";
	}
	@GetMapping("/create")
	public String create (Model model){
		model.addAttribute("spacecraft",new Spacecraft());
		return "form";
	}
	@PostMapping("/save")
	public String save(
			@Valid @ModelAttribute Spacecraft spacecraft,
			BindingResult result
	){
		if(result.hasErrors()){
			return "form";
		}
		service.save(spacecraft);
		return "redirect:/";
	}
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Long id, Model model){
		model.addAttribute("spacecraft",service.getById(id));
		return "form";
	}
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id){
		service.delete(id);
		return "redirect:/";
	}
}
