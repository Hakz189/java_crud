package com.skincareshop.controller;

import com.skincareshop.entity.ServiceItem;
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
import java.util.UUID;

@Controller
@RequestMapping("/services")
public class ServiceController {

    @Autowired
    private ServiceItemRepository repository;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(Paths.get(uploadDir));
    }

    @GetMapping
    public String listServices(Model model) {
        model.addAttribute("services", repository.findAll());
        return "manage-services";
    }

    @PostMapping("/add")
    public String addService(@RequestParam("title") String title,
                             @RequestParam("description") String description,
                             @RequestParam("imageFile") MultipartFile imageFile) {
        ServiceItem item = new ServiceItem();
        item.setTitle(title);
        item.setDescription(description);

        if (!imageFile.isEmpty()) {
            String fileName = saveFile(imageFile);
            item.setImagePath("/uploads/" + fileName);
        }

        repository.save(item);
        return "redirect:/services";
    }

    @PostMapping("/edit/{id}")
    public String editService(@PathVariable("id") Long id,
                              @RequestParam("title") String title,
                              @RequestParam("description") String description,
                              @RequestParam("imageFile") MultipartFile imageFile) {
        ServiceItem item = repository.findById(id).orElseThrow();
        item.setTitle(title);
        item.setDescription(description);

        if (!imageFile.isEmpty()) {
            String fileName = saveFile(imageFile);
            item.setImagePath("/uploads/" + fileName);
        }

        repository.save(item);
        return "redirect:/services";
    }

    @GetMapping("/delete/{id}")
    public String deleteService(@PathVariable("id") Long id) {
        repository.deleteById(id);
        return "redirect:/services";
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
