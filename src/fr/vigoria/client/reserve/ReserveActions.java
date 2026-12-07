package fr.vigoria.client.reserve;

public enum ReserveActions {

    CLEAR(0),
    REGISTER(1),
    OPEN(2);

    /*
     *  FIELDS
     */

    private int action;

    /*
     *  CONSTRUCTOR
     */

    ReserveActions(int action) {

        this.action = action;
    }

    /*
     *  METHODS
     */

    public int getAction() {

        return this.action;
    }

    public static ReserveActions getAction(int action) {

        for(ReserveActions actions : ReserveActions.values()) {

            if(actions.getAction() == action)
                return actions;
        }

        return null;
    }
}
