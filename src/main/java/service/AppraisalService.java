package service;

import entity.Appraisal;
import entity.Artifact;
import repository.AppraisalRepository;
import repository.ArtifactRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;


public class AppraisalService {

    private final ArtifactRepository artifactRepository;
    private final AppraisalRepository appraisalRepository;

    public AppraisalService() {
        this.artifactRepository = new ArtifactRepository();
        this.appraisalRepository = new AppraisalRepository();
    }
    public void createAppraisal() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- ESER LİSTESİ ---");
        List<Artifact> artifacts = artifactRepository.findAll();

        for (Artifact artifact : artifacts) {
            System.out.println("ID: " + artifact.getId()+" | Eser: "+artifact.getTitle());
        }
        System.out.println("Değerleme yapılacak eserin ID'si: ");
        Long artifactId = Long.parseLong(scanner.nextLine());

        Artifact artifact=artifactRepository.findById(artifactId);
        if(artifact == null){
            System.out.println("Eser bulunamadı!");
            return;
        }
        System.out.print("Biçilen Değer (Dolar): ");
        double value = Double.parseDouble(scanner.nextLine());

        System.out.print("Uzman Adı: ");
        String expert = scanner.nextLine();

        Appraisal appraisal =new Appraisal(value, LocalDate.now().atStartOfDay(),expert);
        appraisal.setArtifact(artifact);
        appraisalRepository.save(appraisal);
        System.out.println("Değerleme başarıyla sisteme işlendi.");

    }
}
