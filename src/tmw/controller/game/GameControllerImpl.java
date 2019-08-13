package tmw.controller.game;

import tmw.controller.world.WorldController;

/**
 * 
 *
 */
public class GameControllerImpl implements GameController, Runnable {

    private final WorldController worldController;
    private Long lastNanoTime;
    private boolean isAlive = true;
    private static final long PERIOD = 20;

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} controller to update on each loop
     */
    public GameControllerImpl(final WorldController worldController) {
        this.worldController = worldController;

    }

    @Override
    public void stop() {
        this.isAlive = false;
        Thread.currentThread().interrupt();
    }

    @Override
    public void start() {
        run();
    }

    @Override
    public void run() {
        this.lastNanoTime = Long.valueOf(System.nanoTime());
        while (isAlive) {
            final long currentNanoTime = Long.valueOf(System.nanoTime());
            double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;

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
