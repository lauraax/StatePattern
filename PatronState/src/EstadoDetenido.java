class EstadoDetenido implements EstadoReproduccion {
    @Override
    public void play(ReproductorMusica context) {
        System.out.println("▶️  Iniciando reproducción…");
        context.setEstado(new EstadoReproduciendo());
    }

    @Override
    public void pause(ReproductorMusica context) {
        System.out.println("⚠️  No se puede pausar: está detenido.");
    }

    @Override
    public void stop(ReproductorMusica context) {
        System.out.println("⚠️  Ya estaba detenido.");
    }

    @Override
    public void next(ReproductorMusica context) {
        System.out.println("⏭️  Saltar pista y reproducir.");
        context.setEstado(new EstadoReproduciendo());
    }
}