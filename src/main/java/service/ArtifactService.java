package service;

import entity.Artifact;
import entity.Artist;
import entity.Condition;
import repository.ArtifactRepository;
import repository.ArtistRepository;

import java.util.List;
import java.util.Scanner;



public class ArtifactService {

    private final ArtifactRepository artifactRepository;
    private final ArtistRepository artistRepository;

    public ArtifactService() {
        this.artifactRepository = new ArtifactRepository();
        this.artistRepository = new ArtistRepository();
    }

    public void addArtifact() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== YENİ ESER EKLEME EKRANI ===");
        System.out.println("Eserin sanatçısının ID'sini giriniz: ");
        Long artistId = Long.parseLong(scanner.nextLine());

        Artist artist = artistRepository.findById(artistId);

        if (artist == null) {
            System.out.println("Bu ID ile bir sanatçı bulunamadı!");
            return;
        }
        System.out.println("Seçilen sanatçı: "+artist.getName());

        System.out.println("Eserin Adı: ");
        String title = scanner.nextLine();

        System.out.println("Yapım Yılı: ");
        int year= Integer.parseInt(scanner.nextLine());

        Artifact artifact = new Artifact(title, year, Condition.EXCELLENT);

        artifact.setArtist(artist);
        artifactRepository.save(artifact);

        System.out.println(title+ "başarıyla eklendi ve " +artist.getName()+" ile ilişkilendirildi.");

    }

    public void deleteArtifact() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- SİLİNECEK ESERİ SEÇİN ---");
        List<Artifact> artifacts = artifactRepository.findAll();

        for (Artifact artifact : artifacts) {
            System.out.println("ID: " + artifact.getId() + " | " + artifact.getTitle());
        }

        System.out.print("\nSilmek istediğiniz Eser ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        System.out.print("Bu işlem geri alınamaz! Emin misiniz? (E/H): ");
        String onay = scanner.nextLine();

        if (onay.equalsIgnoreCase("E")) {
            artifactRepository.deleteById(id);
        } else {
            System.out.println("İşlem iptal edildi.");
        }
    }
}
