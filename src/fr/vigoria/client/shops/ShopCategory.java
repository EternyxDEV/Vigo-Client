package fr.vigoria.client.shops;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

import java.util.Arrays;

/**
 * @Author DreaMzy
 * @create 24/07/2022
 */
@Getter
public enum ShopCategory {

    BLOCKS("Blocs", Resource.SHOP_CATEGORY_BLOCKS, Resource.SHOP_CATEGORY_BLOCKS_HOVER),
    POTIONS("Potions", Resource.SHOP_CATEGORY_POTIONS, Resource.SHOP_CATEGORY_POTIONS_HOVER),
    FARMING("Farm", Resource.SHOP_CATEGORY_FARMING, Resource.SHOP_CATEGORY_FARMING_HOVER),
    LOOTS("Loots", Resource.SHOP_CATEGORY_LOOTS, Resource.SHOP_CATEGORY_LOOTS_HOVER),
    ORES("Minerais", Resource.SHOP_CATEGORY_ORES, Resource.SHOP_CATEGORY_ORES_HOVER),
    OTHERS("Autres", Resource.SHOP_CATEGORY_OTHERS, Resource.SHOP_CATEGORY_OTHERS_HOVER),
    ;

    private String name;
    private Resource resource, hoverResource;

    ShopCategory(String name, Resource resource, Resource hoverResource) {
        this.name = name;
        this.resource = resource;
        this.hoverResource = hoverResource;
    }

    public static ShopCategory getCategory(Shop shop) {
        return Arrays.stream(ShopCategory.values()).filter(shopCategory -> shopCategory.name().equalsIgnoreCase(shop.getName()) || shopCategory.getName().equalsIgnoreCase(shop.getName())).findFirst().orElse(null);
    }
}
