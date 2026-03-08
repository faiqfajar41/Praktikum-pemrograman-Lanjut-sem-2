public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private double kecepatan;
    private double waktu;

    public void setNoPlat(String s){
        noPlat = s;
    }
    public void setWarna(String s){
        warna = s;
    }
    public void setManufaktur(String s){
        manufaktur = s;
    }
    public void setKecepatan(double d){
    
        kecepatan = rubahKecepatan(d);
    }
    public void setWaktu(double waktu){
        this.waktu = rubahSekon(waktu);
    }
    public double rubahSekon(double jam){
        return jam * 3600;
    }
    public double rubahKecepatan(double kmh){
        return kmh / 3.6;
    }
    public void displayMessage(){
    System.out.println("Mobil anda adalah bermerek " + manufaktur);
    System.out.println("mempunyai nomor plat " + noPlat);
    System.out.println("serta memiliki warna " + warna);
    System.out.println("dan mampu menempuh kecepatan " + kecepatan + " m/s");
    System.out.println("dengan waktu tempuh " + waktu + " detik");
    System.out.println("dan dapat menempuh jarak " + (hitungJarak() / 1000) + " km");
    }
    public double hitungJarak() {
        return kecepatan * waktu;
    }
}