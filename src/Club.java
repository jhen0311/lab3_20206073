public class Club {
    private String nombre;
    private int cantMiembros;
    private String presidente;
    private String eventos;


    //métodos getters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantMiembros(){
        return cantMiembros;
    }

    public void setCantMiembros(int cantMiembros) {
        this.cantMiembros = cantMiembros;
    }

    public String getPresidente(){
        return presidente;
    }

    public void setPresidente(String presidente){
        this.presidente = presidente;
    }

    public String getEventos(){
        return eventos;
    }

    public void setEventos(String eventos) {
        this.eventos = eventos;
    }
    //constructores

    public Club(String nombre){
        this.setNombre(nombre);
    }









}
