package dk.dream.bande.api;

import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@SuppressWarnings("unused")
public interface BandeAPI {

    boolean bandeExists(int bandeId);

    boolean bandeExists(String bandeName);

    boolean hasBande(UUID uuid);

    boolean hasBandehus(UUID uuid);

    boolean hasBandehus(String bandeName);

    int getBandeId(UUID uuid);

    int getBandeId(String bandeName);

    int getBande(UUID uuid);

    String getBandeName(UUID uuid);

    String getBandeName(String bandeName);

    String getBandeName(int bandeId);

    void sendBandeActionbar(int bandeId, String message);

    List<UUID> getMembers(int bandeId);

    UUID getOwner(int bandeId);

    int getMemberRank(UUID uuid);

    int getBandeLevel(int bandeId);

    boolean isLeader(UUID uuid);

    long getCreationTime(int bandeId);

    int getStat(int bandeId, String stat);

    void addStat(int bandeId, String stat, int amount);

    Set<UUID> getOnlineMembers(int bandeId);

    boolean hasPermission(UUID uuid, String permissionKey);

    void saveBande(int bandeId);

    boolean hasUnlock(int bandeId, String unlock);

    boolean isFFEnabled(int bandeId, UUID uuid);

    boolean toggleFF(int bandeId, Player player);

    Map<Integer, Long> getTop(String stat, int limit);

    static BandeAPI get() {
        return ProviderHolder.provider;
    }

    static void setProvider(BandeAPI provider) {
        ProviderHolder.provider = provider;
    }

    class ProviderHolder {
        private static BandeAPI provider;
    }
}
