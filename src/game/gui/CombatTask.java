package game.gui;

import game.character.Goblin;
import game.character.Hero;

public class CombatTask implements Runnable {

    private Goblin goblin;
    private Hero hero;
    private HeroPanel heroPanel;
    private GameController gameController;

    public CombatTask (Hero hero, Goblin goblin, HeroPanel heroPanel, GameController gameController) {
        this.hero = hero;
        this.goblin = goblin;
        this.heroPanel = heroPanel;
        this.gameController = gameController;
    }

    @Override
    public void run() {
        if (!hero.isAlive() && !goblin.isAlive()) return;

        // Hero attacks first
        hero.attack(goblin);
        gameController.updateUI();

        if (goblin.isAlive()) {
            // Dodging now
            System.out.println("Hero is trying to dodge the enemy");
            heroPanel.enableDodge(true);
            try {
                Thread.sleep (2000);
            } catch (InterruptedException e) {
                System.out.println("Thread is interrupted");
                // Ignore it
            }
            heroPanel.enableDodge(false);

            if (gameController.hasDodged()) {
                System.out.println("Hero dodged successfully, enemy takes recoil damage");
                goblin.takeDamage(2);
            } else {
                System.out.println("Hero did not dodge, enemy will attack");
                goblin.attack(hero);
            }
            gameController.updateUI();
        }

        if (!hero.isAlive()) {
            System.out.println("Hero has fainted");
        }
        if (!goblin.isAlive()) {
            System.out.println("Enemy has been defeated!");
        }
    }

}
