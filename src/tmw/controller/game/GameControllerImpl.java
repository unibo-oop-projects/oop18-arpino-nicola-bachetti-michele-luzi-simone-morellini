package tmw.controller.game;

import tmw.controller.world.WorldController;

/**
 * Class that handle the gameloop.
 *
 */
public class GameControllerImpl implements GameController, Runnable {

    private final WorldController worldController;
    private boolean isAlive = true;
    private static final long PERIOD = 20;
    private static final long NANO_TO_SEC = 1000000000;

    /**
     * Public constructor GameController(worldController worldController).
     * 
     * @param worldController {@link WorldController} controller to update on each loop
     */
    public GameControllerImpl(final WorldController worldController) {
        this.worldController = worldController;

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void stop() {
        this.isAlive = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {
        run();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void run() {
        Long lastNanoTime = Long.valueOf(System.nanoTime());
        while (isAlive) {
            final long currentNanoTime = Long.valueOf(System.nanoTime());
            final double elapsedTime = (currentNanoTime - lastNanoTime) / NANO_TO_SEC;

            this.worldController.toString();
            worldController.updateEntities(elapsedTime);

            worldController.renderEntites();

            // Needs a rework
            // waitForNextFrame(currentNanoTime);
            lastNanoTime = currentNanoTime;

            try {
                Thread.sleep(15);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //System.out.printf("FPS: %f\n", 1/elapsedTime);
        }

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void waitForNextFrame(final long current) {
        final long dt = System.nanoTime() - current;
        if (dt < PERIOD) {
            try {
                Thread.sleep(PERIOD - dt);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

    }
}
