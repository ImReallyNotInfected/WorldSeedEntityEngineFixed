package commands;

import demo_models.bulbasaur.BulbasaurMob;
import demo_models.bulbasaur.BulbasaurModel;
import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;

public class SpawnCommand extends Command {
    public SpawnCommand() {
        super("spawn");

        setDefaultExecutor((sender, _) -> {
            final Player player = (Player) sender;
            try {
//                new BulbasaurMob(player.getInstance(), player.getPosition());
                var model = new BulbasaurModel();
                model.init(player.getInstance(), player.getPosition(), 1f);
                model.addViewer(player);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
