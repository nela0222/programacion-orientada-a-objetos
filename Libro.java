import java.time.Year;

public class Libro {
    private String titulo;
    private String autor;
    private int numPag;
    private int añoPub;

     public Libro() {
        this.titulo = "";
        this.autor = "";
        this.numPag = 0;
        this.añoPub = 0;
    }

      public Libro(String titulo, String autor, int numPag, int añoPub) {
       this.titulo = titulo;
       this.autor = autor;
       this.numPag = numPag;
       this.añoPub = añoPub;
    }

      public String getTitulo() {
          return titulo;
      }

      public void setTitulo(String titulo) {
          this.titulo = titulo;
      }

      public String getAutor() {
          return autor;
      }

      public void setAutor(String autor) {
          this.autor = autor;
      }

      public int getNumPag() {
          return numPag;
      }

      public void setNumPag(int numPag) {
          this.numPag = numPag;
      }

      public int getAñoPub() {
          return añoPub;
      }

      public void setAñoPub(int añoPub) {
          this.añoPub = añoPub;
      }

       public boolean esAntiguo() {
        int añoActual = Year.now().getValue(); 
        return (añoActual - añoPub) > 20;
    }

    @Override
    public String toString() {
        return "Libro{" + "Titulo='" + titulo + '\'' + ", Autor='" + autor + '\'' + ", Numero de paginas=" + numPag + ", Año de publicacion=" + añoPub + '}';
    }

     public static void main(String[] args) {

        Libro libro1 = new Libro("Don quijote de la mancha", "Miguel de Cervantes", 1398, 1605);
        Libro libro2 = new Libro("En el suelo de cielo", "Jordi Sierra i Fabra", 117, 2011);

        System.out.println(libro1);
        System.out.println("Es antiguo? " + libro1.esAntiguo());

        System.out.println(libro2);
        System.out.println("Es antiguo? " + libro2.esAntiguo());
    
     }


     
}
