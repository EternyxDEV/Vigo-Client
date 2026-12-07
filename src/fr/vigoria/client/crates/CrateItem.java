package fr.vigoria.client.crates;

import fr.vigoria.client.utils.IdentifiableItem;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

/**
 * @Author DreaMzy
 * @create 08/03/2024
 */
@Getter
public class CrateItem extends IdentifiableItem {

    private final double chance;
    private final CrateItemRarity rarity;

    public CrateItem(String uniqueId, ItemStack item, double chance, CrateItemRarity rarity) {
        super(uniqueId, item);
        this.chance = chance;
        this.rarity = rarity;
    }

    /**
     * Permet de récupérer les informations d'un objet depuis le serveur
     */
    public static CrateItem readBuffer(PacketBuffer reader) throws IOException {
        String uniqueId = PacketUtils.readString(reader);
        ItemStack item = reader.readItemStackFromBuffer();
        double chance = reader.readDouble();
        CrateItemRarity rarity = PacketUtils.readSafeEnum(CrateItemRarity.class, reader);
        return new CrateItem(uniqueId, item, chance, rarity);
    }
}
