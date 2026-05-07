public class naga extends musuh {
    public naga(){
    super("Naga Putih", 100);
    }
    @Override
    public void serangPemain(){
        System.out.println(this.namaMusuh + " menyembur ice ke udara! Player -50 HP");
    }
    @Override
    public void suaraKhas(){
        System.out.println(this.namaMusuh +" RROOOAAAARRWW!!!!!");
    }
}
