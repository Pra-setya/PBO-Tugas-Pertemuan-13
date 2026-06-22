package siakad_pbo;

public class Mhs {
    private String nim;
    private String nama;
    private double uts;
    private double uas;
    private double tugas;

    // Constructor untuk membuat objek mahasiswa baru
    public Mhs(String nim, String nama, double uts, double uas, double tugas) {
        this.nim = nim;
        this.nama = nama;
        this.uts = uts;
        this.uas = uas;
        this.tugas = tugas;
    }

    // Getter dan Setter (Agar data bisa diakses dengan aman)
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public double getUts() { return uts; }
    public double getUas() { return uas; }
    public double getTugas() { return tugas; }

    // ========================================================
    // LOGIKA OPTIMASI: Perhitungan Nilai Dipindah ke Sini
    // ========================================================
    
    // 1. Hitung Nilai Akhir secara otomatis
    public double getNilaiAkhir() {
        return (0.35 * uts) + (0.35 * uas) + (0.30 * tugas);
    }

    // 2. Tentukan Nilai Huruf berdasarkan Nilai Akhir
    public String getNilaiHuruf() {
        double na = getNilaiAkhir();
        if (na >= 85) return "A";
        else if (na >= 70) return "B";
        else if (na >= 55) return "C";
        else if (na >= 40) return "D";
        else return "E";
    }

    // 3. Tentukan Predikat Kelulusan
    public String getPredikat() {
        String huruf = getNilaiHuruf();
        switch (huruf) {
            case "A": return "Istimewa";
            case "B": return "Baik";
            case "C": return "Cukup";
            case "D": return "Kurang";
            default: return "Sangat Kurang";
        }
    }
}