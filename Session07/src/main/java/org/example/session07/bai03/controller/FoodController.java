package org.example.session07.bai03.controller;


import org.example.session07.bai03.model.Category;
import org.example.session07.bai03.model.Food;
import org.example.session07.bai03.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {

    @Autowired
    private CategoryService categoryService;
    private static List<Food> foods = new ArrayList<>();

    @ModelAttribute("categories")
    public List<Category> getCategories() {
        return categoryService.findAll();
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food/add";
    }

    @PostMapping("/add")
    public String addFood(@ModelAttribute Food food,
                          @RequestParam("image") MultipartFile file,
                          Model model) throws IOException {
        if (file.isEmpty()) {
            model.addAttribute("error", "Phải chọn ảnh!");
            return "food/add";
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") || fileName.endsWith(".png") || fileName.endsWith(".jpeg"))) {
            model.addAttribute("error", "Chỉ chấp nhận jpg/png/jpeg!");
            return "food/add";
        }
        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food/add";
        }

        String uploadDir = "C:/Food_Temp/";
        File dest = new File(uploadDir + fileName);
        file.transferTo(dest);

        food.setImagePath(dest.getAbsolutePath());

        foods.add(food);
        System.out.println("Đã thêm: " + food.getName());
        System.out.println("Tổng số món: " + foods.size());

        model.addAttribute("success", "Thêm thành công!");

        return "food/add";
    }
}