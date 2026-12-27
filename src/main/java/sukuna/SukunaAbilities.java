package sukuna;

import arc.util.Timer;
import mindustry.content.Fx;
import mindustry.entities.Damage;
import mindustry.game.Team;
import mindustry.gen.Call;
import mindustry.gen.Player;

import static mindustry.Vars.net;

public class SukunaAbilities {

    public static void activateDismantle(Player player, float x, float y, float angle) {
        if (!net.server()) return;
        if (player == null || player.dead() || player.unit() == null) return;
        if (!player.unit().within(x, y, 120f)) return;

        Damage.damage(player.team(), x, y, 60f, 50f);
        Call.effect(Fx.pointShockwave, x, y, angle, player.team().color);
    }

    public static void activateCleave(Player player, float x, float y, float angle) {
        if (!net.server()) return;
        if (player == null || player.dead() || player.unit() == null) return;
        if (!player.unit().within(x, y, 120f)) return;

        Damage.damage(player.team(), x, y, 80f, 70f);
        Call.effect(Fx.pointShockwave, x, y, angle, player.team().color);
    }

    public static void activateFuga(Player player, float x, float y, float angle) {
        if (!net.server()) return;
        if (player == null || player.dead() || player.unit() == null) return;
        if (!player.unit().within(x, y, 150f)) return;

        Damage.damage(player.team(), x, y, 100f, 100f);
        Call.effect(Fx.pointShockwave, x, y, angle, player.team().color);
    }

    public static void activateWorldCuttingSlash(Player player, float x, float y, float angle) {
        if (!net.server()) return;
        if (player == null || player.dead() || player.unit() == null) return;
        if (!player.unit().within(x, y, 200f)) return;

        Damage.damage(player.team(), x, y, 120f, 150f);
        Call.effect(Fx.pointShockwave, x, y, angle, player.team().color);
    }

    public static void activateShrine(Player player, float x, float y) {
        if (!net.server()) return;
        if (player == null || player.dead() || player.unit() == null) return;
        if (!player.unit().within(x, y, 150f)) return;

        final Team team = player.team();
        final float px = x, py = y;

        Damage.damage(team, px, py, 120f, 60f);
        Call.effect(Fx.pointShockwave, px, py, 0f, team.color);

        Timer.schedule(() -> {
            Damage.damage(team, px, py, 120f, 20f);
            Call.effect(Fx.pointShockwave, px, py, 0f, team.color);
        }, 0.5f, 0.5f, 19);
    }
}
