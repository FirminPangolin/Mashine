package fr.firmin.mashine;

import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class NPC extends Entity implements Talker{
    private int dialogueStage = 0;

    public NPC(int x, int y){
        super(EntityType.NPC, "Jean", x, y, 0);
    }

    @Override
    public boolean isNear(Player p){
        int distX = p.getPosX() - this.getPosX();
        int distY = p.getPosY() - this.getPosY();

        distX = distX * distX;
        distY = distY * distY;

        return Math.sqrt(distX + distY) < 150;
    }

    @Override
    public String talk(){
        StringBuilder sb = new StringBuilder();

        switch (dialogueStage){
            case 0 -> {
                sb.append("Bonjour, visiteur");
            }
            case 1 -> {
                sb.append("Bienvenue dans ce monde cruel...");
            }
        }

        return sb.toString();
    }

    public void increaseDialogueStage(){
        dialogueStage += 1;
    }
}
