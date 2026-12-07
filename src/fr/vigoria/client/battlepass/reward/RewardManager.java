package fr.vigoria.client.battlepass.reward;

import org.lwjgl.Sys;

import java.util.ArrayList;
import java.util.List;

public class RewardManager {
    public static List<RewardFree> rewardFree = new ArrayList<>();
    public static List<RewardFree> rewardPremium = new ArrayList<>();
    public static List<RewardFree> rewardPremium2 = new ArrayList<>();

    public static void clear() {
        rewardFree.clear();
        rewardPremium.clear();
        rewardPremium2.clear();
    }


    public static void addToFree(RewardFree item){
        boolean flag = false;
        for (RewardFree items : rewardFree){
            if (item.getId() == items.getId()){
                flag = true;
            }
        }
        if (!flag){
            rewardFree.add(item);
        }
    }

    public static void addToPremium(RewardFree item){
        boolean flag = false;
        for (RewardFree items : rewardPremium){
            if (item.getId() == items.getId()){
                flag = true;
            }
        }
        if (!flag){
            rewardPremium.add(item);
        }
    }
    
    public static void addToPremium2(RewardFree item){
        boolean flag = false;
        for (RewardFree items : rewardPremium2){
            if (item.getId() == items.getId()){
                flag = true;
            }
        }
        if (!flag){
            rewardPremium2.add(item);
        }
    }
}
