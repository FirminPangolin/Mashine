package fr.firmin.mashine;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public abstract class Entity {
    private EntityType type;
    private String name;

    private Texture texture;
    private Sprite sprite;

    private int posX;
    private int posY;
    private int speed;

    public Entity(EntityType type, String name, int x, int y, int speed){
        this.type = type;
        this.name = name;
        this.posX = x;
        this.posY = y;
        this.speed = speed;
        texture = new Texture("truc.png");
        sprite = new Sprite(texture);
    }

    //Getters

    public EntityType getType(){
        return type;
    }

    public String getName(){
        return name;
    }

    public Texture getTexture(){
        return texture;
    }

    public int getPosX(){
        return posX;
    }

    public int getPosY(){
        return posY;
    }

    public Sprite getSprite(){
        return sprite;
    }

    //Setter
    public void move(boolean moveX, boolean moveY, int xDir, int yDir){
        posX += speed * ((moveX) ? 1 : 0) * xDir;
        posY += speed * ((moveY) ? 1 : 0) * yDir;
    }

    @Override
    public String toString(){
        return getType().toString() + " " + name;
    }
}
