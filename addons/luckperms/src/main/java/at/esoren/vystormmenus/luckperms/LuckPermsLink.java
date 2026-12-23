package at.esoren.vystormmenus.luckperms;

import java.util.List;
import java.util.Optional;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.group.Group;

/** LuckPerms public API (net.luckperms:api, compile time only). Loaded only when LuckPerms is enabled. */
final class LuckPermsLink {
    private LuckPermsLink() {}

    static Optional<List<String>> groups() {
        return Optional.of(LuckPermsProvider.get().getGroupManager().getLoadedGroups().stream().map(Group::getName).toList());
    }
}
