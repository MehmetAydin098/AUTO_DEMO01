package com.autotech.model;

import com.autotech.exception.UyumsuzParcaVeLiftException;

import java.util.List;

/**
 * Serviste arıza kaydı açılabilen, parça değişimi yapılabilen ve
 * servis geçmişi takip edilebilen varlıklar (taşıtlar) için sözleşme tanımlar.
 */
public interface Onarilabilir {

    /**
     * Taşıt için yeni bir arıza veya ekspertiz kaydı oluşturur.
     *
     * @param arizaAciklamasi Tespit edilen arızanın veya şikayetin açıklaması
     */
    void arizaKaydiAc(String arizaAciklamasi);

    /**
     * Taşıtta parça değişimi gerçekleştirir ve parçanın taşıtın motor tipine
     * uyumlu olup olmadığını denetler.
     *
     * @param parcaAdi        Değiştirilecek yedek parçanın adı
     * @param uyumluMotorTipi Parçanın uyumlu olduğu yakıt/motor tipi
     * @throws UyumsuzParcaVeLiftException Parça taşıtın motor veya araç tipine uyumsuzsa fırlatılır
     */
    void parcaDegistir(String parcaAdi, YakitVeMotorTipi uyumluMotorTipi) throws UyumsuzParcaVeLiftException;

    /**
     * Taşıta ait tüm arıza, parça değişimi ve servis işlemi kayıtlarını döndürür.
     *
     * @return Servis geçmişi kayıtlarının listesi
     */
    List<String> servisGecmisiniGetir();
}

