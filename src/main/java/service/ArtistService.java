package service;

import entity.Artifact;
import entity.Artist;
import repository.ArtistRepository;

import java.util.List;
import java.util.Scanner;

public class ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistService() {
       this.artistRepository = new ArtistRepository();

    }

    public void addArtist(){

        Scanner scanner=new Scanner(System.in);

        System.out.println("=== Yeni Sanatçı Ekle ===");
        System.out.println("Sanatçı Adı: ");
        String name=scanner.nextLine();

        if(name.trim().isEmpty()){
            System.out.println("Sanatçı adı boş olamaz!");
            return;
        }
        System.out.println("Biyografi: ");
        String bio =scanner.nextLine();

        Artist newArtist =new Artist(name,bio);
        artistRepository.save(newArtist);
        System.out.println(name+ "sisteme  başarıyla eklendi.");
    }

    public void listAllArtists(){
        List<Artist> artists=artistRepository.findAll();

        if(artists.isEmpty()){
            System.out.println("Henüz kayıtlı sanatçı yok!");
            return;
        }

        System.out.println("\n-------------------------------------------------------------");
        System.out.printf("| %-5s | %-25s | %-20s |\n", "ID", "SANATÇI ADI", "ESER SAYISI");
        System.out.println("-------------------------------------------------------------");

        for (Artist artist:artists) {

            int eserSayisi =artist.getArtifacts().size();

            System.out.printf("| %-5d | %-25s | %-20d |\n",
                    artist.getId(),
                    artist.getName(),
                    eserSayisi);
        }
        System.out.println("-------------------------------------------------------------");

        }

    public void showArtistDetails() {
        Scanner scanner = new Scanner(System.in);
        listAllArtists();

        System.out.print("\nDetaylarını görmek istediğiniz Sanatçı ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        Artist artist = artistRepository.findByIdWithArtifacts(id);

        if (artist == null) {
            System.out.println("Bu ID ile kayıtlı sanatçı yok.");
            return;
        }


        System.out.println("\n=========================================");
        System.out.println(" SANATÇI DETAY KARTI");
        System.out.println("=========================================");
        System.out.println("ID        : " + artist.getId());
        System.out.println("İsim      : " + artist.getName());
        System.out.println("Biyografi : " + artist.getBiography());
        System.out.println("-----------------------------------------");


        if (artist.getArtifacts().isEmpty()) {
            System.out.println("Bu sanatçıya ait henüz bir eser girilmemiş.");
        } else {
            System.out.println("\n--- ESER KOLEKSİYONU ---");
            System.out.printf("| %-5s | %-25s | %-6s | %-12s |\n", "ID", "ESER ADI", "YIL", "KONDİSYON");
            System.out.println("------------------------------------------------------------");

            // Eserleri döngüyle yazdır
            for (Artifact a : artist.getArtifacts()) {
                System.out.printf("| %-5d | %-25s | %-6d | %-12s |\n",
                        a.getId(),
                        a.getTitle(),
                        a.getYear(),
                        a.getCondition());
            }
            System.out.println("------------------------------------------------------------");
        }
    }

    public void deleteArtist() {
        Scanner scanner = new Scanner(System.in);

        listAllArtists();

        System.out.print("\nSilmek istediğiniz Sanatçı ID: ");
        String idInput = scanner.nextLine();
        Long id = Long.parseLong(idInput);

        System.out.println("DİKKAT: Bu sanatçıyı silerseniz, ona ait BÜTÜN ESERLER de silinecek!");
        System.out.print("Bu işlem geri alınamaz. Emin misiniz? (E/H): ");
        String onay = scanner.nextLine();

        if (onay.equalsIgnoreCase("E")) {
            artistRepository.deleteById(id);
        } else {
            System.out.println("İşlem iptal edildi.");
        }
    }
    }

