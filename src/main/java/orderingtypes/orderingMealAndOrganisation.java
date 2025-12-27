package orderingtypes;

import giveanorder.Bithday;
import giveanorder.Kına;
import java.util.Scanner;

public class orderingMealAndOrganisation {

    private SiparisDeposu depo;
    private Scanner scanner;

    public orderingMealAndOrganisation(SiparisDeposu gelenDepo) {
        this.depo = gelenDepo;
        this.scanner = new Scanner(System.in);
    }

    // Ana Menü Metodu
    public void orderChoice() {
        System.out.println("Sipariş Türünü Seçiniz:");
        System.out.println("1- Sadece Organizasyon");
        System.out.println("2- Sadece Yemek");
        System.out.println("3- Hem Yemek Hem Organizasyon");

        int anaSecim = scanner.nextInt();
        scanner.nextLine(); // Buffer temizle

        switch (anaSecim) {
            case 1:
                organizasyonSiparisiVer(); // Sadece organizasyon metodunu çağır
                break;

            case 2:
                yemekSiparisiVer(); // Sadece yemek metodunu çağır
                break;

            case 3:
                System.out.println("--- ÖNCE ORGANİZASYON BİLGİLERİNİ ALALIM ---");
                organizasyonSiparisiVer(); // Önce organizasyonu hallet

                System.out.println("\n--- ŞİMDİ YEMEK BİLGİLERİNİ ALALIM ---");
                yemekSiparisiVer(); // Sonra yemeği hallet
                break;

            default:
                System.out.println("Hatalı seçim.");
        }
    }

    // --- YARDIMCI METOT 1: Organizasyon İşlemleri ---
    private void organizasyonSiparisiVer() {
        System.out.println("Organizasyon Türü: 1-Doğum Günü, 2-Kına...");
        int orgSecim = scanner.nextInt();
        scanner.nextLine();

        SadeceOrganizasyonSiparişiVermek yeniOrg = null;

        if (orgSecim == 1) {
            yeniOrg = new Bithday(); // Soruları sorar ve oluşturur
        } else if (orgSecim == 2) {
            yeniOrg = new Kına();
        }

        if (yeniOrg != null) {
            // Deponun ilgili bölümüne ekliyoruz
            depo.organizasyonEkle(yeniOrg);
            System.out.println("Organizasyon sepete eklendi.");
        }
    }

    // --- YARDIMCI METOT 2: Yemek İşlemleri ---
    private void yemekSiparisiVer() {
        System.out.println("Hangi yemeği istersiniz? (Örn: Hamburger, Pizza)");
        String yemekAdi = scanner.nextLine();

        // Deponun yemek bölümüne ekliyoruz
        depo.yemekEkle(yemekAdi);
        System.out.println("Yemek sepete eklendi.");
    }
}