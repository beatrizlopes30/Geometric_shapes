package model.entities;

 public abstract class Forma {
    private String cor;
    private String formato;

     public Forma(String cor, String formato) {
         this.cor = cor;
         this.formato = formato;
     }

     public String getCor() {
         return cor;
     }

     public void setCor(String cor) {
         this.cor = cor;
     }

     public String getFormato() {
         return formato;
     }

     public void setFormato(String formato) {
         this.formato = formato;
     }

     private String Definindo_a_cor (String color){
        return "sua cor é " + cor;
    }
    private String Definindo_a_forma (String forma){
        return "sua cor é " + forma;
    }
}