package com.autotech.model;

/**
 * Bir taşıtın veya servis iş emrinin atölyedeki yaşam döngüsü aşamalarını temsil eder.
 */
public enum ServisDurumu {
    KABUL_EDILDI("Kabul Edildi", 1),
    EKSPERTIZDE("Ekspertizde", 2),
    PARCA_BEKLENIYOR("Parça Bekleniyor", 3),
    ONARIMDA("Onarımda", 4),
    KALITE_KONTROL("Kalite Kontrol", 5),
    TESLIME_HAZIR("Teslime Hazır", 6),
    TESLIM_EDILDI("Teslim Edildi", 7),
    IPTAL_EDILDI("İptal Edildi", 0);

    private final String gorunenAd;
    private final int asamaSirasi;

    ServisDurumu(String gorunenAd, int asamaSirasi) {
        this.gorunenAd = gorunenAd;
        this.asamaSirasi = asamaSirasi;
    }

    public String getGorunenAd() {
        return gorunenAd;
    }

    public int getAsamaSirasi() {
        return asamaSirasi;
    }

    /**
     * İş emrinin hâlâ serviste aktif olarak devam edip etmediğini döndürür.
     */
    public boolean aktifMi() {
        return this != TESLIM_EDILDI && this != IPTAL_EDILDI;
    }

    /**
     * Tahmini teslim tarihine göre gecikme kontrolüne tabi olup olmadığını döndürür.
     */
    public boolean gecikmeKontroluneTabiMi() {
        return aktifMi() && this != TESLIME_HAZIR;
    }

    /**
     * Standart servis akışındaki bir sonraki aşamayı döndürür.
     * Son aşamalarda (TESLIM_EDILDI, IPTAL_EDILDI) mevcut durumu korur.
     */
    public ServisDurumu sonrakiAsama() {
        return switch (this) {
            case KABUL_EDILDI -> EKSPERTIZDE;
            case EKSPERTIZDE -> PARCA_BEKLENIYOR;
            case PARCA_BEKLENIYOR -> ONARIMDA;
            case ONARIMDA -> KALITE_KONTROL;
            case KALITE_KONTROL -> TESLIME_HAZIR;
            case TESLIME_HAZIR -> TESLIM_EDILDI;
            case TESLIM_EDILDI, IPTAL_EDILDI -> this;
        };
    }

    /**
     * Enum sabit adından veya görünen Türkçe addan ServisDurumu bulur.
     * Dosya ve veritabanı okumalarında kolaylık sağlar.
     */
    public static ServisDurumu metindenBul(String metin) {
        if (metin == null || metin.isBlank()) {
            throw new IllegalArgumentException("Servis durumu metni boş olamaz.");
        }
        String aranan = metin.trim();
        for (ServisDurumu durum : values()) {
            if (durum.name().equalsIgnoreCase(aranan) || durum.gorunenAd.equalsIgnoreCase(aranan)) {
                return durum;
            }
        }
        throw new IllegalArgumentException("Geçersiz servis durumu: " + metin);
    }

    @Override
    public String toString() {
        return gorunenAd;
    }
}

