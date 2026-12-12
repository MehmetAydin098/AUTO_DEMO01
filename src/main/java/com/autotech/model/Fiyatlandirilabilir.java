package com.autotech.model;

/**
 * Maliyeti hesaplanabilen, KDV ve iskonto uygulanabilen ve fatura detayı
 * üretilebilen servis işlemleri için sözleşme tanımlar.
 */
public interface Fiyatlandirilabilir {

    /**
     * Standart hizmet ve yedek parça KDV oranı (%20).
     */
    double VARSAYILAN_KDV_ORANI = 0.20;

    /**
     * İşlemin (varsa iskonto sonrası) ara toplamı üzerinden KDV tutarını hesaplar.
     *
     * @return Hesaplanan KDV tutarı (TL)
     */
    double kdvHesapla();

    /**
     * İşlem tutarına belirtilen yüzde oranında iskonto uygular.
     *
     * @param iskontoYuzdesi 0 ile 100 arasında iskonto yüzdesi (ör. 10 -> %10)
     * @return İskonto uygulandıktan sonraki net (KDV hariç) tutar (TL)
     */
    double iskontoUygula(double iskontoYuzdesi);

    /**
     * İşçilik, parça, iskonto, KDV ve genel toplam kalemlerini içeren
     * okunabilir fatura detay metnini oluşturur.
     *
     * @return Biçimlendirilmiş fatura detayı
     */
    String faturaDetayiOlustur();
}

