package fr.vigoria.client.auctions;

import fr.vigoria.client.utils.Colors;
import lombok.Getter;
import fr.vigoria.client.auctions.AuctionItem;

import java.util.Comparator;

@Getter
public enum AuctionFilter {

    ALPHABETIC_FILTER("Alphabétique", "A | Z", Colors.WHITE, new Comparator<AuctionItem>() {
        @Override
        public int compare(AuctionItem firstItem, AuctionItem secondItem) {
            return firstItem.getItem().getDisplayName().compareTo(secondItem.getItem().getDisplayName());
        }
    }),
    HIGH_PRICE_FILTER("Prix Decroissant", "+ | -", Colors.WHITE, new Comparator<AuctionItem>() {
        @Override
        public int compare(AuctionItem firstItem, AuctionItem secondItem) {
            return -Double.compare(firstItem.getPrice(), secondItem.getPrice());
        }
    }),
    LOWER_PRICE_FILTER("Prix Croissant", "- | +", Colors.WHITE, new Comparator<AuctionItem>() {
        @Override
        public int compare(AuctionItem firstItem, AuctionItem secondItem) {
            return Double.compare(firstItem.getPrice(), secondItem.getPrice());
        }
    });

    private final String title;
    private final String name;
    private final Colors color;
    private final Comparator<AuctionItem> comparator;

    AuctionFilter(String title, String name, Colors color, Comparator<AuctionItem> comparator) {
        this.title = title;
        this.name = name;
        this.color = color;
        this.comparator = comparator;
    }

    public static AuctionFilter getNextFilter(AuctionFilter filter) {
        if(filter == null) {
            return ALPHABETIC_FILTER;
        } else if(filter == ALPHABETIC_FILTER) {
            return HIGH_PRICE_FILTER;
        } else if(filter == HIGH_PRICE_FILTER) {
            return LOWER_PRICE_FILTER;
        } else if(filter == LOWER_PRICE_FILTER) {
            return null;
        }
        return ALPHABETIC_FILTER;
    }
}