package fr.firmin.mashine;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class MashineGame extends ApplicationAdapter {
    private SpriteBatch batch; //Plateau

    private Player player; //Joueur
    private NPC jean;

    private BitmapFont font;

    @Override
    public void create() {
        //Appelé à l'init
        batch = new SpriteBatch(); //Plateau sur lequel on dessine

        player = new Player(0, 0, 5);
        System.out.println(player);

        jean = new NPC(500, 250);
        System.out.println(jean);

        font = new BitmapFont();
        font.setColor(Color.WHITE);
        font.getData().setScale(2f);
    }

    @Override
    public void render() {
        //Appelé à chaque frame
        getInputs(player);

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        batch.begin();

        batch.draw(player.getSprite(), player.getPosX(), player.getPosY(), 128, 128);
        batch.draw(jean.getSprite(), jean.getPosX(), jean.getPosY(), 128, 128);

        if (getShouldTalk(jean)){
            font.draw(batch, jean.talk(), jean.getPosX(), jean.getPosY() + 200);
            skipDialog(jean);
        }

        batch.end();
    }

    @Override
    public void dispose() {
        //Méthode de free en gros
        batch.dispose();
    }

    public void getInputs(Player p){
        if (Gdx.input.isKeyPressed(Input.Keys.D)){
            player.move(true, false, 1, 0);
        }
        else if (Gdx.input.isKeyPressed(Input.Keys.A)){
            player.move(true, false, -1, 0);
        }
        else if (Gdx.input.isKeyPressed(Input.Keys.W)){
            player.move(false, true, 0, 1);
        }
        else if (Gdx.input.isKeyPressed(Input.Keys.S)){
            player.move(false, true, 0, -1);
        }
    }

    public boolean getShouldTalk(NPC n) {
        return n.isNear(player);
    }

    public void skipDialog(NPC n){
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)){
            n.increaseDialogueStage();
        }
    }
}
