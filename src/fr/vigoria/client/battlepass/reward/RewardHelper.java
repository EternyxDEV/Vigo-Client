package fr.vigoria.client.battlepass.reward;

public class RewardHelper {
    public static RewardAction getAction(int id) {
        RewardAction ret = null;

        for (RewardAction actions : RewardAction.values()) {
            if (actions.getId() == id) {
                ret = actions;
            }
        }
        return ret;
    }
}
