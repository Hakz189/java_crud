package com.skincareshop.config;

import com.skincareshop.entity.ServiceItem;
import com.skincareshop.repository.ServiceItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ServiceItemRepository serviceRepository;

    public DataSeeder(ServiceItemRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public void run(String... args) {
        if (serviceRepository.count() == 0) {
            ServiceItem skinAnalysis = new ServiceItem();
            skinAnalysis.setTitle("Skin Analysis");
            skinAnalysis.setDescription("Personalized consultation to understand your skin type and needs.");
            serviceRepository.save(skinAnalysis);

            ServiceItem facialTreatments = new ServiceItem();
            facialTreatments.setTitle("Facial Treatments");
            facialTreatments.setDescription("Relaxing and rejuvenating facials using our premium products.");
            serviceRepository.save(facialTreatments);

            ServiceItem customRoutine = new ServiceItem();
            customRoutine.setTitle("Custom Routine");
            customRoutine.setDescription("We build a step-by-step skincare routine just for you.");
            serviceRepository.save(customRoutine);

            System.out.println("Seeded 3 default services into the database.");
        }
    }
}
