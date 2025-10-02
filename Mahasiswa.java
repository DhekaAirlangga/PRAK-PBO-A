//class mahasiswa
class Mahasiswa {
    //atribut class mahasiswa
    String npm;
    String nama;  
    String jurusan;
    double ipk;

    //constructor
    Mahasiswa(String paramNama,String paramJurusan , String paramNpm, double paramIpk ) {
        this.nama = paramNama;
        this.jurusan = paramJurusan;
        this.npm = paramNpm;
        this.ipk = paramIpk;
    }

    //method
    void tampilData() {
        System.out.println("Nama     : " + this.nama);
        System.out.println("Jurusan  : " + this.jurusan);
        System.out.println("NPM      : " + this.npm);
        System.out.println("IPK      : " + this.ipk); 
    }

}



