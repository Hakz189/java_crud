package com.skincareshop.controller;

import com.skincareshop.entity.ShopProduct;
import com.skincareshop.entity.ServiceItem;
import com.skincareshop.repository.ShopProductRepository;
import com.skincareshop.repository.ServiceItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Controller
public class ShopProductController {
    
    @Autowired
    private ShopProductRepository repository;

    @Autowired
    private ServiceItemRepository serviceRepository;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(Paths.get(uploadDir));
    }

    @GetMapping("/")
    public String welcome(Model model) {
        model.addAttribute("services", serviceRepository.findAll());
        model.addAttribute("featuredProducts", repository.findByIsFeaturedTrue());
        return "welcome";
    }

    @GetMapping("/dashboard")
    public String listProducts(Model model) {
        model.addAttribute("products", repository.findAll());
        return "index";
    }

    @GetMapping("/shop")
    public String publicShop(Model model) {
        model.addAttribute("products", repository.findAll());
        return "shop";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new ShopProduct());
        return "add-product";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute ShopProduct product, 
                             @RequestParam("imageFile") MultipartFile imageFile) {
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        if(product.getIsFeatured() == null) product.setIsFeatured(false);
        
        if (!imageFile.isEmpty()) {
            String fileName = saveFile(imageFile);
            product.setImage("/uploads/" + fileName);
        } else if (product.getImage() == null) {
            product.setImage("");
        }

        repository.save(product);
        return "redirect:/dashboard";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        ShopProduct product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        return "edit-product";
    }

    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable("id") Long id, 
                                @ModelAttribute ShopProduct product,
                                @RequestParam("imageFile") MultipartFile imageFile) {
        ShopProduct existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        
        if (!imageFile.isEmpty()) {
            String fileName = saveFile(imageFile);
            existing.setImage("/uploads/" + fileName);
        } else if (product.getImage() != null && !product.getImage().isEmpty()) {
            existing.setImage(product.getImage());
        }

        existing.setIsFeatured(product.getIsFeatured() != null ? product.getIsFeatured() : false);
        existing.setUpdatedAt(LocalDateTime.now());
        repository.save(existing);
        return "redirect:/dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        ShopProduct product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        repository.delete(product);
        return "redirect:/dashboard";
    }

    private String saveFile(MultipartFile file) {
        try {
            byte[] bytes = file.getBytes();
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path path = Paths.get(uploadDir, fileName);
            Files.write(path, bytes);
            return fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
