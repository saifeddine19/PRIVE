package saif;

public class Voiture {

    private String marque;
    private float prix;

    public Voiture(String m,float p){
        this.marque=m;
        this.prix=p;
    }
    public String getMarque() {
        return marque;
    }
    public float getPrix() {
        return prix;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }
}
