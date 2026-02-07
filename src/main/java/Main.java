import service.AppraisalService;
import service.ArtifactService;
import service.ArtistService;
import util.HibernateUtil;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArtistService artistService = new ArtistService();
        ArtifactService artifactService = new ArtifactService();

        AppraisalService appraisalService = new AppraisalService();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=========================================");
            System.out.println("        DEĞERLİ KOLEKSİYON YÖNETİMİ   ");
            System.out.println("=========================================");
            System.out.println("1- Sanatçıları Listele (Özet)");
            System.out.println("2- Sanatçı Detayını ve Eserlerini Listele");
            System.out.println("3- Yeni Sanatçı Ekle");
            System.out.println("4- Yeni Eser Ekle");
            System.out.println("5- Değerleme Gir");
            System.out.println("6- Eser Sil");
            System.out.println("7- Sanatçı Sil");
            System.out.println("8- Çıkış");
            System.out.print("Seçiminiz: ");

            String secim = scanner.nextLine();

            switch (secim) {
                case "1" -> artistService.listAllArtists();

                case "2" -> artistService.showArtistDetails();

                case "3" -> artistService.addArtist();

                case "4" -> {
                    artistService.listAllArtists();
                    artifactService.addArtifact();
                }

                case "5" -> appraisalService.createAppraisal();

                case "6" -> artifactService.deleteArtifact();

                case "7" -> artistService.deleteArtist();

                case "8" -> {
                    System.out.println("Çıkış yapılıyor...");
                    HibernateUtil.shutdown();
                    System.exit(0);
                }

                default -> System.out.println("Geçersiz seçim, tekrar deneyin!");
            }
        }
    }
}