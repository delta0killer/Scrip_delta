package sukuna;

import arc.scene.ui.TextButton;
import arc.scene.ui.layout.Table;
import mindustry.Vars;
import mindustry.gen.Player;
import mindustry.ui.Styles;

public class SukunaHud {

    private static Table abilityTable;

    public static void load() {
        abilityTable = new Table();
        abilityTable.background(Styles.black6);
        abilityTable.margin(4f);

        addButton("Dismantle", () -> {
            Player p = Vars.player;
            if (p != null && !p.dead() && p.unit() != null)
                SukunaAbilities.activateDismantle(p, p.unit().x, p.unit().y, p.unit().rotation);
        });

        addButton("Cleave", () -> {
            Player p = Vars.player;
            if (p != null && !p.dead() && p.unit() != null)
                SukunaAbilities.activateCleave(p, p.unit().x, p.unit().y, p.unit().rotation);
        });

        addButton("Fuga", () -> {
            Player p = Vars.player;
            if (p != null && !p.dead() && p.unit() != null)
                SukunaAbilities.activateFuga(p, p.unit().x, p.unit().y, p.unit().rotation);
        });

        addButton("WCS", () -> {
            Player p = Vars.player;
            if (p != null && !p.dead() && p.unit() != null)
                SukunaAbilities.activateWorldCuttingSlash(p, p.unit().x, p.unit().y, p.unit().rotation);
        });

        addButton("Shrine", () -> {
            Player p = Vars.player;
            if (p != null && !p.dead() && p.unit() != null)
                SukunaAbilities.activateShrine(p, p.unit().x, p.unit().y);
        });

        Table container = new Table();
        container.setFillParent(true);
        container.top().right();
        container.add(abilityTable).pad(10f);
        Vars.ui.hudGroup.add(container);
    }

    private static void addButton(String text, Runnable action) {
        TextButton btn = new TextButton(text, Styles.cleart);
        btn.clicked(action);
        abilityTable.add(btn).size(110f, 44f).pad(2f).row();
    }
}
