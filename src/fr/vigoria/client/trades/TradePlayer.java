package fr.vigoria.client.trades;

import com.google.common.collect.Sets;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.Set;

@Getter
public class TradePlayer {

	private String name;
	private ItemStack[] contents;
    private Set<Integer> selecteds;
    private double money, maxMoney;
    private int credits, maxCredits;
    private @Setter boolean isReady;
    
    /*
     * Permet de vérifier si cet objet représente le joueur ciblé
     */
    public boolean isAssociatedAt(String name) {
        return this.name.equalsIgnoreCase(name);
    }
    
    /*
     * Permet de vérifier si le joueur à selectionné cet objet
     */
    public boolean hasSelected(int index) {
    	return this.selecteds.contains(index);
    }
    
    /*
     * Permet de lire les données provenant d'un packet
     */
    public void readDatas(PacketBuffer reader) throws IOException {
    	this.name = PacketUtils.readString(reader);
    	int itemsCount = reader.readInt();
    	this.contents = new ItemStack[itemsCount];
    	for(int count = 0; count < itemsCount; count++) {
    		boolean isNull = reader.readBoolean();
    		if(!isNull) {
    			ItemStack item = reader.readItemStackFromBuffer();
    			this.contents[count] = item;
    		}
    	}
    	int selectedsCount = reader.readInt();
    	this.selecteds = Sets.newHashSet();
    	for(int index = 0; index < selectedsCount; index++) {
    		int selected = reader.readInt();
    		this.selecteds.add(selected);
    	}
    	this.money = reader.readDouble();
    	this.credits = reader.readInt();
    	this.isReady = reader.readBoolean();
        //Valeurs maximales pour les devises
    	this.maxMoney = reader.readDouble();
    	this.maxCredits = reader.readInt();
    }
}
