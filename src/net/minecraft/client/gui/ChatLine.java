package net.minecraft.client.gui;

import net.minecraft.util.IChatComponent;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChatLine
{
    /** GUI Update Counter value this Line was created at */
    private final int updateCounterCreated;
    private final IChatComponent lineString;

    /**
     * int value to refer to existing Chat Lines, can be 0 which means unreferrable
     */
    private final int chatLineID;
    private final long createdAtMillis;
    private final String clock;
    private static final String __OBFID = "CL_00000627";

    public ChatLine(int p_i45000_1_, IChatComponent p_i45000_2_, int p_i45000_3_)
    {
        this(p_i45000_1_, p_i45000_2_, p_i45000_3_, System.currentTimeMillis());
    }

    public ChatLine(int p_i45000_1_, IChatComponent p_i45000_2_, int p_i45000_3_, long createdAtMillis)
    {
        this.lineString = p_i45000_2_;
        this.updateCounterCreated = p_i45000_1_;
        this.chatLineID = p_i45000_3_;
        this.createdAtMillis = createdAtMillis;
        this.clock = new SimpleDateFormat("HH:mm").format(new Date(createdAtMillis));
    }

    public IChatComponent func_151461_a()
    {
        return this.lineString;
    }

    public int getUpdatedCounter()
    {
        return this.updateCounterCreated;
    }

    public int getChatLineID()
    {
        return this.chatLineID;
    }

    public long getCreatedAtMillis() { return createdAtMillis; }
    public String getClock() { return clock; }
}
