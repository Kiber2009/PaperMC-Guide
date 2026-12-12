package io.github.kiber2009.plugin.guide.commands;

import io.github.kiber2009.plugin.guide.NamespacedKeyPersistentDataType;
import io.papermc.paper.persistence.PersistentDataContainerView;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class ItemCommand implements CommandExecutor {
    private final Plugin plugin;

    public ItemCommand(final Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(final @NotNull CommandSender sender, final @NotNull Command command,
                             final @NotNull String label, final @NotNull String @NotNull [] args) {
        final ItemStack stack = ItemStack.of(Material.ACACIA_LOG, 10);

        stack.editMeta((meta) -> {
            meta.itemName(Component.text("Пальмовое бревно"));
        });

        stack.editPersistentDataContainer((container) -> {
            container.set(new NamespacedKey(plugin, "custom_data"), NamespacedKeyPersistentDataType.INSTANCE,
                    new NamespacedKey(plugin, "abc"));
        });

        if (sender instanceof final Player player) {
            final ItemStack hand = player.getInventory().getItemInMainHand();
            if (hand.getAmount() > 0) {
                final PersistentDataContainerView view = hand.getPersistentDataContainer();
                if (view.has(new NamespacedKey(plugin, "custom_data"))) {
                    sender.sendMessage(Component.text(Objects.requireNonNull(view
                            .get(new NamespacedKey(plugin, "custom_data"), NamespacedKeyPersistentDataType.INSTANCE)).asString()));
                }
            }

            player.getInventory().addItem(stack);
        }

        return true;
    }
}
