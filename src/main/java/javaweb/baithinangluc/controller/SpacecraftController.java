package javaweb.baithinangluc.controller;

import javaweb.baithinangluc.entity.Spacecraft;
import javaweb.baithinangluc.repository.SpacecraftRepository;
import javaweb.baithinangluc.service.SpacecraftService;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/spacecrafts)
public class SpacecraftController {
   private final SpacecraftService spacecraftService;
   @GetMapping
    public String list(Module module){
       module.addAttribute("spacecrafts", spacecraftService.findAll());
       return "list"
   }
   @GetMapping"/add"
    public String addForm(Model model){
       model.addAttribute("spacecraft", new Spacecraft());
       return "add";
   }
   @PostMapping("/add")
    public String add(Spacecraft spacecraft){
       @ModelAttribute("spacecraft") Spacecraft spacecraft1;
       Model model
   }
}
