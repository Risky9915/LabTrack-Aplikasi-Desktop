package model;

public class Aset {

    private int idAset;
    private String kodeAset;
    private String namaAset;
    private String kondisi;
    private String status;

    // Constructor dari database
    public Aset(int idAset, String kodeAset, String namaAset, String kondisi, String status) {
        this.idAset = idAset;
        this.kodeAset = kodeAset;
        this.namaAset = namaAset;
        this.kondisi = kondisi;
        this.status = status;
    }

    // Constructor untuk insert
    public Aset(String kodeAset, String namaAset, String kondisi, String status) {
        this.kodeAset = kodeAset;
        this.namaAset = namaAset;
        this.kondisi = kondisi;
        this.status = status;
    }
    
    @Override
public String toString() {
    return kodeAset + " - " + namaAset;
}

    public int getIdAset() {
        return idAset;
    }

    public String getKodeAset() {
        return kodeAset;
    }

    public String getNamaAset() {
        return namaAset;
    }

    public String getKondisi() {
        return kondisi;
    }

    public String getStatus() {
        return status;
    }
}