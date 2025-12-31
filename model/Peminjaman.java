package model;

public class Peminjaman {

    private int idPinjam;
    private int idAset;
    private String namaPeminjam;
    private String tanggalPinjam;
    private String tanggalKembali;
    private String status;

    public Peminjaman(int idAset, String namaPeminjam, String tanggalPinjam, String status) {
        this.idAset = idAset;
        this.namaPeminjam = namaPeminjam;
        this.tanggalPinjam = tanggalPinjam;
        this.status = status;
    }

    public int getIdAset() { return idAset; }
    public String getNamaPeminjam() { return namaPeminjam; }
    public String getTanggalPinjam() { return tanggalPinjam; }
    public String getStatus() { return status; }
}