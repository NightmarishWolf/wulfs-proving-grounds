package wulfsproving;

import arc.scene.ui.layout.*;
import arc.util.*;
import mindustry.gen.*;
import mindustry.mod.*;
import mindustry.type.*;
import mindustry.ui.*;
import mindustry.world.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.meta.*;

import java.lang.reflect.*;

import static mindustry.Vars.*;

/**
 * Wülfs Proving Grounds: the test content for the Wülfs Client sprite editor. Every block here ships with a
 * placeholder sprite; the client writes your sprites over them in the loaded texture atlas, live.
 * This mod has no code that needs the client: without it, the blocks are just plain placeholders.
 */
public class ProvingGrounds extends Mod{
    /** Test content can be built anywhere except the campaign. */
    public static final BuildVisibility notCampaign = new BuildVisibility(() -> state == null || !state.isCampaign());
    static Method configure;
    static boolean looked;

    @Override
    public void loadContent(){
        String[][] blocks = {{"1", "a", "b", "c", "d"}, {"2", "a", "b", "c"}, {"3", "a", "b"}, {"4", "a", "b"}};
        for(String[] group : blocks){
            int size = Integer.parseInt(group[0]);
            for(int i = 1; i < group.length; i++) new TestBlock("test-block-" + size + group[i], size);
        }
        for(String l : new String[]{"a", "b", "c", "d"}) new Floor("test-floor-" + l, 3);
        for(String l : new String[]{"a", "b"}){
            StaticWall w = new StaticWall("test-wall-" + l);
            w.variants = 2;
        }
        for(String l : new String[]{"a", "b"}){
            OverlayFloor o = new OverlayFloor("test-overlay-" + l);
            o.variants = 3;
        }
        for(String l : new String[]{"a", "b"}){
            Prop p = new StaticProp("test-prop-" + l);
            p.variants = 2;
            p.breakable = true;
            p.alwaysReplace = true;
        }
    }

    /** The client's tap menu, found by name so this mod also loads in the plain game. */
    static @Nullable Method clientMenu(){
        if(!looked){
            looked = true;
            try{
                configure = Class.forName("wulfsclient.sprites.Sprites").getMethod("configure", Building.class, Table.class);
            }catch(Throwable ignored){}
        }
        return configure;
    }

    public static class TestBlock extends Block{
        public TestBlock(String name, int size){
            super(name);
            this.size = size;
            solid = true;
            update = false;
            destructible = true;
            rotate = true;
            rotateDraw = true;
            drawArrow = false;
            quickRotate = true;
            configurable = true;
            health = 80 * size * size;
            buildCostMultiplier = 0.1f;
            requirements(Category.effect, notCampaign, ItemStack.empty);
            buildType = TestBuild::new;
        }

        public class TestBuild extends Building{
            @Override
            public void buildConfiguration(Table table){
                Method m = clientMenu();
                if(m != null){
                    try{
                        m.invoke(null, this, table);
                        return;
                    }catch(Throwable t){
                        Log.err("[Wülfs Proving Grounds] sprite menu", t);
                    }
                }
                table.background(Styles.black6);
                table.add("[lightgray]Draw sprites for this block with Wülfs Client.").pad(8f);
            }
        }
    }
}
