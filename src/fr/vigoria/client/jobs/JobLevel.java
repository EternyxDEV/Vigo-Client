package fr.vigoria.client.jobs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.item.ItemStack;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 14/11/2022
 */
@Getter @AllArgsConstructor
public class JobLevel {
    private final int level;
    private final int experienceNeeded;
    private final List<ItemStack> rewards;
    private final List<ItemStack> lockedCrafts;
}
