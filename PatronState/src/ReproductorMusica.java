public class ReproductorMusica {
    private EstadoReproduccion estado;

    public ReproductorMusica() {
        this.estado = new EstadoDetenido(); // Estado inicial
    }

    void setEstado(EstadoReproduccion nuevoEstado) {
        this.estado = nuevoEstado;
    }

    // Los métodos delegan la acción al estado actual
    public void play() {
        estado.play(this);
    }

    public void pause() {
        estado.pause(this);
    }

    public void stop() {
        estado.stop(this);
    }

    public void next() {
        estado.next(this);
    }
}