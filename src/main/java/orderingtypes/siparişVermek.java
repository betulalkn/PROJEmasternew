package orderingtypes;

import foodtypes.Normalyemek;
import foodtypes.VeganYemek;
import foodtypes.vejeteryanYemek;
import giveanorder.Bithday;
import giveanorder.KonseptParti;
import giveanorder.Kına;
import giveanorder.Nikah;

import java.util.Scanner;


public class siparişVermek {

    Scanner scanner= new Scanner(System.in);
    SiparisDeposu depo;

    public siparişVermek(){
        System.out.println("Sipariş türünü giriniz.");
        System.out.println("1- organizasyon siparişi vermek istiyorum");
        System.out.println("2- yemek siparişi vermek istiyorum");
        System.out.println("3- yemek ve organizasyon siparişi vermek istiyorum ");
    }
    public void siparişVermek( int sipariştürü){ //overloading

        if (sipariştürü ==1){
            scanner.nextLine();
            System.out.println("İsteğiniz organizasyon siparişi vermek istiyorum olarak kabul edildi.");

            System.out.println("Vermek istediğiniz organizasyon türünü seçiniz.");
            System.out.println("1- Doğum günü");
            System.out.println("2- Konsept parti");
            System.out.println("3- Nişan");
            System.out.println("4-Kına");
            int organizasyontürü= scanner.nextInt();

            if(organizasyontürü==1){
            SadeceOrganizasyonSiparişiVermek dogumgünüsiparişi= new Bithday();
            dogumgünüsiparişi.aksesuarlar();
            dogumgünüsiparişi.numberOfPeople();
            dogumgünüsiparişi.waiterPreference();
            dogumgünüsiparişi.dj();
            dogumgünüsiparişi.tercihler();
            dogumgünüsiparişi.dosyayaYaz();
            }

            if(organizasyontürü==2){

            SadeceOrganizasyonSiparişiVermek konseptPartisiparişi= new KonseptParti();
            konseptPartisiparişi.aksesuarlar();
            konseptPartisiparişi.numberOfPeople();
            konseptPartisiparişi.waiterPreference();
            konseptPartisiparişi.dj();
            konseptPartisiparişi.tercihler();
            konseptPartisiparişi.dosyayaYaz();
            }

            if( organizasyontürü==3){
                SadeceOrganizasyonSiparişiVermek nikahsiparişi= new Nikah();
                nikahsiparişi.aksesuarlar();
                nikahsiparişi.numberOfPeople();
                nikahsiparişi.waiterPreference();
                nikahsiparişi.dj();
                nikahsiparişi.tercihler();
                nikahsiparişi.dosyayaYaz();
            }
            if (organizasyontürü==4) {
                SadeceOrganizasyonSiparişiVermek kınasiparisi = new Kına();
                kınasiparisi.aksesuarlar();
                kınasiparisi.numberOfPeople();
                kınasiparisi.waiterPreference();
                kınasiparisi.dj();
                kınasiparisi.tercihler();
                kınasiparisi.dosyayaYaz();
            }
        }


            if(sipariştürü==2){
                System.out.println("Siparişiniz yemek şiparişi vermek istiyorum olarak alındı.");
                System.out.println("Vermek istediğiniz yemek türünü seçiniz.");
                System.out.println("1-Normal yemek");
                System.out.println("2-Vejeteryan yemek");
                System.out.println("3-Vegan yemek");
                int yemektürü= scanner.nextInt();

                if(yemektürü==1){
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new Normalyemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();
                }

                else if (yemektürü==2) {
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new vejeteryanYemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();

                } else if (yemektürü==3) {
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new VeganYemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();

                }
                else {
                    System.out.println("yanlış tercih yaptınız.");
                }

            }
            if (sipariştürü==3){
                // --- 3. HEM YEMEK HEM ORGANİZASYON (İSTEDİĞİN KISIM) ---


                    System.out.println("\n--- BÖLÜM 1: ORGANİZASYON SEÇİMİ ---");
                    // Organizasyon Kodlarını Kopyaladık
                    System.out.println("Vermek istediğiniz organizasyon türünü seçiniz.");
                    System.out.println("1- Doğum günü\n2- Konsept parti\n3- Nişan\n4- Kına");
                    int organizasyontürü = scanner.nextInt();

                    SadeceOrganizasyonSiparişiVermek orgSiparis = null;

                    if(organizasyontürü==1) orgSiparis = new Bithday();
                    if(organizasyontürü==2) orgSiparis = new KonseptParti();
                    if(organizasyontürü==3) orgSiparis = new Nikah();
                    if(organizasyontürü==4) orgSiparis = new Kına();

                    if (orgSiparis != null) {
                        orgSiparis.aksesuarlar();
                        orgSiparis.numberOfPeople();
                        orgSiparis.waiterPreference();
                        orgSiparis.dj();
                        orgSiparis.tercihler();
                        orgSiparis.dosyayaYaz();
                        depo.organizasyonEkle(orgSiparis); // Depoya kaydet
                        System.out.println(">> Organizasyon sepete eklendi.");
                    }

                    System.out.println("\n--- BÖLÜM 2: YEMEK SEÇİMİ ---");
                    // Yemek Kodlarını Kopyaladık
                    System.out.println("Vermek istediğiniz yemek türünü seçiniz.");
                    System.out.println("1-Normal yemek\n2-Vejeteryan yemek\n3-Vegan yemek");
                    int yemektürü = scanner.nextInt();

                    SadeceYemekSiparişiVermek yemekSiparis = null;

                    if(yemektürü==1) yemekSiparis = new Normalyemek();
                    else if (yemektürü==2) yemekSiparis = new vejeteryanYemek();
                    else if (yemektürü==3) yemekSiparis = new VeganYemek();
                    else System.out.println("yanlış tercih yaptınız.");

                    if (yemekSiparis != null) {
                        yemekSiparis.yemekadı();
                        yemekSiparis.kişisayisi();
                        yemekSiparis.icecektercihi();
                        yemekSiparis.tatlitercihi();
                        yemekSiparis.yemekDosyayaYaz();
                        depo.yemekEkle("Yemek Siparişi (Karma Menü)"); // Depoya kaydet
                        System.out.println(">> Yemek sepete eklendi.");
                    }

                    System.out.println("\nHer iki siparişiniz de başarıyla alındı.");

            }



}
}
