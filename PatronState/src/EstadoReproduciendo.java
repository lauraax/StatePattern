class EstadoReproduciendo implements EstadoReproduccion {
    @Override
    public void play(ReproductorMusica context) {
        System.out.println("⚠️  Ya se está reproduciendo.");
    }

    @Override
    public void pause(ReproductorMusica context) {
        System.out.println("⏸️  Pausando…");
        context.setEstado(new EstadoPausado());
    }

    @Override
    public void stop(ReproductorMusica context) {
        System.out.println("⏹️  Deteniendo…");
        context.setEstado(new EstadoDetenido());
    }

    @Override
    public void next(ReproductorMusica context) {
        System.out.println("⏭️  Siguiente pista…");
        // Permanece en el mismo estado (Reproduciendo)
    }
}