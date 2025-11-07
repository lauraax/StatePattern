class EstadoPausado implements EstadoReproduccion {
    @Override
    public void play(ReproductorMusica context) {
        System.out.println("▶️  Reanudando desde pausa…");
        context.setEstado(new EstadoReproduciendo());
    }

    @Override
    public void pause(ReproductorMusica context) {
        System.out.println("⚠️  Ya estaba en pausa.");
    }

    @Override
    public void stop(ReproductorMusica context) {
        System.out.println("⏹️  Deteniendo…");
        context.setEstado(new EstadoDetenido());
    }

    @Override
    public void next(ReproductorMusica context) {
        System.out.println("⏭️  Siguiente pista (seguirá en pausa)...");
        // Permanece en pausa
    }
}