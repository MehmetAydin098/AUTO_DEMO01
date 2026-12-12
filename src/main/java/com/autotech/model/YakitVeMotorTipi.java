package com.autotech.model;

/**
 * Servise kabul edilen taşıtların yakıt ve motor mimarisini tanımlar.
 * Yedek parça ve uzman teknisyen uyumluluk kontrollerinde temel ölçüt olarak kullanılır.
 */
public enum YakitVeMotorTipi {
    DIZEL("Dizel İçten Yanmalı", false, false),
    ELEKTRIKLI("Tam Elektrikli (EV)", true, false),
    AGIR_DIZEL("Ağır Vasıta Dizel", false, true),
    BENZINLI("Benzinli İçten Yanmalı", false, false),
    HIBRIT("Hibrit (Benzin + Elektrik)", true, false);

    private final String aciklama;
    private final boolean yuksekVoltajIcerir;
    private final boolean agirVasitaMotoruMu;

    YakitVeMotorTipi(String aciklama, boolean yuksekVoltajIcerir, boolean agirVasitaMotoruMu) {
        this.aciklama = aciklama;
        this.yuksekVoltajIcerir = yuksekVoltajIcerir;
        this.agirVasitaMotoruMu = agirVasitaMotoruMu;
    }

    public String getAciklama() {
        return aciklama;
    }

    public boolean isYuksekVoltajIcerir() {
        return yuksekVoltajIcerir;
    }

    public boolean isAgirVasitaMotoruMu() {
        return agirVasitaMotoruMu;
    }

    /**
     * Motorun içten yanmalı bileşene sahip olup olmadığını döndürür.
     * Örneğin yağ/yakıt filtresi veya enjektör gibi parçaların uyumluluk kontrolünde kullanılır.
     */
    public boolean ictenYanmaliMi() {
        return this != ELEKTRIKLI;
    }

    /**
     * Enum sabit adından veya açıklamadan YakitVeMotorTipi bulur.
     */
    public static YakitVeMotorTipi metindenBul(String metin) {
        if (metin == null || metin.isBlank()) {
            throw new IllegalArgumentException("Yakıt ve motor tipi boş olamaz.");
        }
        String aranan = metin.trim();
        for (YakitVeMotorTipi tip : values()) {
            if (tip.name().equalsIgnoreCase(aranan) || tip.aciklama.equalsIgnoreCase(aranan)) {
                return tip;
            }
        }
        throw new IllegalArgumentException("Geçersiz yakıt/motor tipi: " + metin);
    }

    @Override
    public String toString() {
        return aciklama;
    }
}

