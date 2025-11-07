public interface EstadoReproduccion {
    void play(ReproductorMusica context);
    void pause(ReproductorMusica context);
    void stop(ReproductorMusica context);
    void next(ReproductorMusica context);
}