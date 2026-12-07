package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.guis.VigoriaMenuStyle;
import fr.vigoria.client.icons.RankPrefixIcons;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class GuiNewChat extends Gui
{
    private static final int CLOSED_MESSAGE_STEP = 13;
    private static final long FAST_CHAT_STACK_WINDOW_MS = 2500L;
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft field_146247_f;
    private final List field_146248_g = new ArrayList();
    private final List field_146252_h = new ArrayList();
    private final List field_146253_i = new ArrayList();
    private int field_146250_j;
    private boolean field_146251_k;
    private String fastChatLastMessage;
    private int fastChatCount;
    private int fastChatWrappedLineCount;
    private long fastChatLastMessageAt;
    private ChatLine fastChatHistoryLine;
    private static final String __OBFID = "CL_00000669";

    public GuiNewChat(Minecraft p_i1022_1_)
    {
        this.field_146247_f = p_i1022_1_;
    }

    public void func_146230_a(int p_146230_1_)
    {
        if (this.func_146241_e()) return; // GuiChat draws the open chat inside its panel.
        if (this.field_146247_f.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN)
        {
            int var2 = this.func_146232_i();
            boolean var3 = false;
            int var4 = 0;
            int var5 = this.field_146253_i.size();
            float var6 = this.field_146247_f.gameSettings.chatOpacity * 0.9F + 0.1F;

            if (var5 > 0)
            {
                if (this.func_146241_e())
                {
                    var3 = true;
                }

                float var7 = this.func_146244_h();
                int var8 = MathHelper.ceiling_float_int((float)this.func_146228_f() / var7);
                GL11.glPushMatrix();
                GL11.glTranslatef(2.0F, 20.0F, 0.0F);
                GL11.glScalef(var7, var7, 1.0F);
                int var9;
                int var11;
                int var14;

                for (var9 = 0; var9 + this.field_146250_j < this.field_146253_i.size() && var9 < var2; ++var9)
                {
                    ChatLine var10 = (ChatLine)this.field_146253_i.get(var9 + this.field_146250_j);

                    if (var10 != null)
                    {
                        var11 = p_146230_1_ - var10.getUpdatedCounter();

                        if (var11 < 200 || var3)
                        {
                            double var12 = (double)var11 / 200.0D;
                            var12 = 1.0D - var12;
                            var12 *= 10.0D;

                            if (var12 < 0.0D)
                            {
                                var12 = 0.0D;
                            }

                            if (var12 > 1.0D)
                            {
                                var12 = 1.0D;
                            }

                            var12 *= var12;
                            var14 = (int)(255.0D * var12);

                            if (var3)
                            {
                                var14 = 255;
                            }

                            var14 = (int)((float)var14 * var6);
                            ++var4;

                            //Vigoria
                            boolean isFastChat = ConfigManager.getInstance().getConfig().isEnableFastChat();
                            if(isFastChat) {
                                var14 = (int)(255.0F * var6);
                            }
                            //--------------------------------------------

                            if (var14 > 3)
                            {
                                int var15 = 4;
                                int var16 = -var9 * CLOSED_MESSAGE_STEP;
                                String var17 = this.getDisplayText(var10);
                                int pillWidth = Math.min(var8 + 12, this.field_146247_f.fontRenderer.getStringWidth(var17) + 18);
                                int pillAlpha = Math.min(175, var14 * 2 / 3);
                                VigoriaMenuStyle.rounded(var15 - 4, var16 - 10, pillWidth, 12,
                                        pillAlpha << 24 | 0x303033);
                                this.field_146247_f.fontRenderer.drawStringWithShadow(var17, var15, var16 - 8, 16777215 + (var14 << 24));
                                GL11.glDisable(GL11.GL_ALPHA_TEST);
                            }
                        }
                    }
                }

                if (var3)
                {
                    var9 = this.field_146247_f.fontRenderer.FONT_HEIGHT;
                    GL11.glTranslatef(-3.0F, 0.0F, 0.0F);
                    int var18 = var5 * var9 + var5;
                    var11 = var4 * var9 + var4;
                    int var19 = this.field_146250_j * var11 / var5;
                    int var13 = var11 * var11 / var18;

                    if (var18 != var11)
                    {
                        var14 = var19 > 0 ? 170 : 96;
                        int var20 = this.field_146251_k ? 13382451 : 3355562;
                        drawRect(0, -var19, 2, -var19 - var13, var20 + (var14 << 24));
                        drawRect(2, -var19, 1, -var19 - var13, 13421772 + (var14 << 24));
                    }
                }

                GL11.glPopMatrix();
            }
        }
    }

    public void drawOpenChat(VigoriaChatLayout layout) {
        if (this.field_146247_f.gameSettings.chatVisibility == EntityPlayer.EnumChatVisibility.HIDDEN) return;
        float scale = this.func_146244_h();
        int opacity = (int)(255.0F * (this.field_146247_f.gameSettings.chatOpacity * 0.9F + 0.1F));
        int rows = Math.min(layout.visibleRows(scale), this.field_146253_i.size() - this.field_146250_j);
        if (rows <= 0) return;
        GL11.glPushMatrix();
        GL11.glTranslatef(layout.messageX(), layout.messageBottom(), 0.0F);
        GL11.glScalef(scale, scale, 1.0F);
        for (int i = 0; i < rows; i++) {
            ChatLine line = (ChatLine) this.field_146253_i.get(i + this.field_146250_j);
            int y = -9 * (i + 1);
            this.field_146247_f.fontRenderer.drawStringWithShadow(line.getClock(), -38, y,
                    opacity << 24 | 0x88898C);
            this.field_146247_f.fontRenderer.drawStringWithShadow(
                    this.getDisplayText(line), 0, y,
                    opacity << 24 | 0xFFFFFF);
        }
        GL11.glPopMatrix();
        if (this.field_146253_i.size() > layout.visibleRows(scale)) {
            int trackTop = layout.messageTop();
            int trackBottom = layout.messageBottom();
            int trackH = trackBottom - trackTop;
            int thumbH = Math.max(12, trackH * layout.visibleRows(scale) / this.field_146253_i.size());
            int maxScroll = Math.max(1, this.field_146253_i.size() - layout.visibleRows(scale));
            int thumbY = trackBottom - thumbH - (trackH - thumbH) * this.field_146250_j / maxScroll;
            drawRect(layout.right() - 4, trackTop, layout.right() - 2, trackBottom, 0x664A4A4D);
            drawRect(layout.right() - 4, thumbY, layout.right() - 2, thumbY + thumbH, 0xCC929296);
        }
    }

    public void func_146231_a()
    {
        this.field_146253_i.clear();
        this.field_146252_h.clear();
        this.field_146248_g.clear();
        this.resetFastChatStack();
    }

    public void func_146227_a(IChatComponent p_146227_1_)
    {
        this.func_146234_a(p_146227_1_, 0);
    }

    public void func_146234_a(IChatComponent p_146234_1_, int p_146234_2_)
    {
        this.func_146237_a(p_146234_1_, p_146234_2_, this.field_146247_f.ingameGUI.getUpdateCounter(), false, System.currentTimeMillis());
        logger.info("[CHAT] " + p_146234_1_.getUnformattedText());
    }

    private String func_146235_b(String p_146235_1_)
    {
        return Minecraft.getMinecraft().gameSettings.chatColours ? p_146235_1_ : EnumChatFormatting.getTextWithoutFormattingCodes(p_146235_1_);
    }

    private String getDisplayText(ChatLine line)
    {
        return this.getDisplayText(line.func_151461_a().getFormattedText());
    }

    private String getDisplayText(String text)
    {
        return this.field_146247_f.gameSettings.chatColours
                ? RankPrefixIcons.decorateChat(text)
                : EnumChatFormatting.getTextWithoutFormattingCodes(text);
    }

    private void func_146237_a(IChatComponent p_146237_1_, int p_146237_2_, int p_146237_3_, boolean p_146237_4_, long createdAtMillis)
    {
        boolean trackFastChatMessage = false;
        if (!p_146237_4_)
        {
            boolean fastChatEnabled = ConfigManager.getInstance().getConfig().isEnableFastChat();
            if (fastChatEnabled && p_146237_2_ == 0)
            {
                long now = System.currentTimeMillis();
                String messageKey = p_146237_1_.getFormattedText();
                boolean repeated = messageKey.equals(this.fastChatLastMessage)
                        && now >= this.fastChatLastMessageAt
                        && now - this.fastChatLastMessageAt <= FAST_CHAT_STACK_WINDOW_MS;

                if (repeated)
                {
                    // Replace the previous copy in both chat lists with an updated count.
                    for (int i = 0; i < this.fastChatWrappedLineCount && !this.field_146253_i.isEmpty(); i++)
                    {
                        this.field_146253_i.remove(0);
                    }
                    if (this.fastChatHistoryLine != null)
                    {
                        this.field_146252_h.remove(this.fastChatHistoryLine);
                    }
                    ++this.fastChatCount;
                    p_146237_1_ = p_146237_1_.createCopy();
                    p_146237_1_.appendSibling(new ChatComponentText(" §7(x" + this.fastChatCount + ")"));
                }
                else
                {
                    this.fastChatLastMessage = messageKey;
                    this.fastChatCount = 1;
                    this.fastChatWrappedLineCount = 0;
                    this.fastChatHistoryLine = null;
                }
                this.fastChatLastMessageAt = now;
                trackFastChatMessage = true;
            }
            else
            {
                this.resetFastChatStack();
            }
        }

        if (p_146237_2_ != 0)
        {
            this.func_146242_c(p_146237_2_);
        }

        int var5 = this.getMessageWrapWidth();
        int var6 = 0;
        ChatComponentText var7 = new ChatComponentText("");
        ArrayList var8 = Lists.newArrayList();
        ArrayList var9 = Lists.newArrayList(p_146237_1_);

        for (int var10 = 0; var10 < var9.size(); ++var10)
        {
            IChatComponent var11 = (IChatComponent)var9.get(var10);
            String var12 = this.func_146235_b(var11.getChatStyle().getFormattingCode() + var11.getUnformattedTextForChat());
            int var13 = this.field_146247_f.fontRenderer.getStringWidth(var12);
            ChatComponentText var14 = new ChatComponentText(var12);
            var14.setChatStyle(var11.getChatStyle().createShallowCopy());
            boolean var15 = false;

            if (var6 + var13 > var5)
            {
                String var16 = this.field_146247_f.fontRenderer.trimStringToWidth(var12, var5 - var6, false);
                String var17 = var16.length() < var12.length() ? var12.substring(var16.length()) : null;

                if (var17 != null && var17.length() > 0)
                {
                    int var18 = var16.lastIndexOf(" ");

                    if (var18 >= 0 && this.field_146247_f.fontRenderer.getStringWidth(var12.substring(0, var18)) > 0)
                    {
                        var16 = var12.substring(0, var18);
                        var17 = var12.substring(var18);
                    }

                    ChatComponentText var19 = new ChatComponentText(var17);
                    var19.setChatStyle(var11.getChatStyle().createShallowCopy());
                    var9.add(var10 + 1, var19);
                }

                var13 = this.field_146247_f.fontRenderer.getStringWidth(var16);
                var14 = new ChatComponentText(var16);
                var14.setChatStyle(var11.getChatStyle().createShallowCopy());
                var15 = true;
            }

            if (var6 + var13 <= var5)
            {
                var6 += var13;
                var7.appendSibling(var14);
            }
            else
            {
                var15 = true;
            }

            if (var15)
            {
                var8.add(var7);
                var6 = 0;
                var7 = new ChatComponentText("");
            }
        }

        var8.add(var7);
        boolean var20 = this.func_146241_e();
        IChatComponent var22;

        for (Iterator var21 = var8.iterator(); var21.hasNext(); this.field_146253_i.add(0, new ChatLine(p_146237_3_, var22, p_146237_2_, createdAtMillis)))
        {
            var22 = (IChatComponent)var21.next();

            if (var20 && this.field_146250_j > 0)
            {
                this.field_146251_k = true;
                this.func_146229_b(1);
            }
        }

        while (this.field_146253_i.size() > 100)
        {
            this.field_146253_i.remove(this.field_146253_i.size() - 1);
        }

        if (!p_146237_4_)
        {
            this.field_146252_h.add(0, new ChatLine(p_146237_3_, p_146237_1_, p_146237_2_, createdAtMillis));

            while (this.field_146252_h.size() > 100)
            {
                this.field_146252_h.remove(this.field_146252_h.size() - 1);
            }
        }

        if (trackFastChatMessage)
        {
            this.fastChatWrappedLineCount = var8.size();
            this.fastChatHistoryLine = this.field_146252_h.isEmpty() ? null : (ChatLine)this.field_146252_h.get(0);
        }
    }

    private void resetFastChatStack()
    {
        this.fastChatLastMessage = null;
        this.fastChatCount = 0;
        this.fastChatWrappedLineCount = 0;
        this.fastChatLastMessageAt = 0L;
        this.fastChatHistoryLine = null;
    }

    public void func_146245_b()
    {
        this.field_146253_i.clear();
        this.resetScroll();

        for (int var1 = this.field_146252_h.size() - 1; var1 >= 0; --var1)
        {
            ChatLine var2 = (ChatLine)this.field_146252_h.get(var1);
            this.func_146237_a(var2.func_151461_a(), var2.getChatLineID(), var2.getUpdatedCounter(), true, var2.getCreatedAtMillis());
        }
    }

    public List func_146238_c()
    {
        return this.field_146248_g;
    }

    public void func_146239_a(String p_146239_1_)
    {
        if (this.field_146248_g.isEmpty() || !((String)this.field_146248_g.get(this.field_146248_g.size() - 1)).equals(p_146239_1_))
        {
            this.field_146248_g.add(p_146239_1_);
        }
    }

    public void resetScroll()
    {
        this.field_146250_j = 0;
        this.field_146251_k = false;
    }

    public void func_146229_b(int p_146229_1_)
    {
        this.field_146250_j += p_146229_1_;
        int var2 = this.field_146253_i.size();

        if (this.field_146250_j > var2 - this.func_146232_i())
        {
            this.field_146250_j = var2 - this.func_146232_i();
        }

        if (this.field_146250_j <= 0)
        {
            this.field_146250_j = 0;
            this.field_146251_k = false;
        }
    }

    public IChatComponent func_146236_a(int p_146236_1_, int p_146236_2_)
    {
        if (this.func_146241_e()) return getOpenChatComponent(p_146236_1_, p_146236_2_);
        if (!this.func_146241_e())
        {
            return null;
        }
        else
        {
            ScaledResolution var3 = new ScaledResolution(this.field_146247_f, this.field_146247_f.displayWidth, this.field_146247_f.displayHeight);
            int var4 = var3.getScaleFactor();
            float var5 = this.func_146244_h();
            int var6 = p_146236_1_ / var4 - 3;
            int var7 = p_146236_2_ / var4 - 27;
            var6 = MathHelper.floor_float((float)var6 / var5);
            var7 = MathHelper.floor_float((float)var7 / var5);

            if (var6 >= 0 && var7 >= 0)
            {
                int var8 = Math.min(this.func_146232_i(), this.field_146253_i.size());

                if (var6 <= MathHelper.floor_float((float)this.func_146228_f() / this.func_146244_h()) && var7 < this.field_146247_f.fontRenderer.FONT_HEIGHT * var8 + var8)
                {
                    int var9 = var7 / this.field_146247_f.fontRenderer.FONT_HEIGHT + this.field_146250_j;

                    if (var9 >= 0 && var9 < this.field_146253_i.size())
                    {
                        ChatLine var10 = (ChatLine)this.field_146253_i.get(var9);
                        int var11 = 0;
                        Iterator var12 = var10.func_151461_a().iterator();

                        while (var12.hasNext())
                        {
                            IChatComponent var13 = (IChatComponent)var12.next();

                            if (var13 instanceof ChatComponentText)
                            {
                                var11 += this.field_146247_f.fontRenderer.getStringWidth(this.func_146235_b(((ChatComponentText)var13).getChatComponentText_TextValue()));

                                if (var11 > var6)
                                {
                                    return var13;
                                }
                            }
                        }
                    }

                    return null;
                }
                else
                {
                    return null;
                }
            }
            else
            {
                return null;
            }
        }
    }

    private IChatComponent getOpenChatComponent(int rawX, int rawY) {
        ScaledResolution resolution = new ScaledResolution(this.field_146247_f,
                this.field_146247_f.displayWidth, this.field_146247_f.displayHeight);
        VigoriaChatLayout layout = new VigoriaChatLayout(this.field_146247_f,
                resolution.getScaledWidth(), resolution.getScaledHeight());
        int x = rawX / resolution.getScaleFactor();
        int y = resolution.getScaledHeight() - rawY / resolution.getScaleFactor() - 1;
        if (x < layout.messageX() || x >= layout.right() - 5
                || y < layout.messageTop() || y >= layout.messageBottom()) return null;
        float scale = this.func_146244_h();
        int row = (int) ((layout.messageBottom() - y - 1) / (9.0F * scale));
        int index = row + this.field_146250_j;
        if (index < 0 || index >= this.field_146253_i.size()) return null;
        int textX = (int) ((x - layout.messageX()) / scale);
        ChatLine line = (ChatLine) this.field_146253_i.get(index);
        StringBuilder visiblePrefix = new StringBuilder();
        for (Object part : line.func_151461_a()) {
            IChatComponent component = (IChatComponent) part;
            visiblePrefix.append(component.getChatStyle().getFormattingCode());
            visiblePrefix.append(component.getUnformattedTextForChat());
            visiblePrefix.append(EnumChatFormatting.RESET);
            if (this.field_146247_f.fontRenderer.getStringWidth(
                    this.getDisplayText(visiblePrefix.toString())) > textX) return component;
        }
        return null;
    }

    public boolean func_146241_e()
    {
        return this.field_146247_f.currentScreen instanceof GuiChat;
    }

    public void func_146242_c(int p_146242_1_)
    {
        Iterator var2 = this.field_146253_i.iterator();
        ChatLine var3;

        while (var2.hasNext())
        {
            var3 = (ChatLine)var2.next();

            if (var3.getChatLineID() == p_146242_1_)
            {
                var2.remove();
            }
        }

        var2 = this.field_146252_h.iterator();

        while (var2.hasNext())
        {
            var3 = (ChatLine)var2.next();

            if (var3.getChatLineID() == p_146242_1_)
            {
                var2.remove();
                break;
            }
        }
    }

    public int func_146228_f()
    {
        return func_146233_a(this.field_146247_f.gameSettings.chatWidth);
    }

    private int getMessageWrapWidth()
    {
        float scale = Math.max(0.1F, this.func_146244_h());
        int vanillaWidth = MathHelper.floor_float((float) this.func_146228_f() / scale);
        ScaledResolution resolution = new ScaledResolution(this.field_146247_f,
                this.field_146247_f.displayWidth, this.field_146247_f.displayHeight);
        VigoriaChatLayout layout = new VigoriaChatLayout(this.field_146247_f,
                resolution.getScaledWidth(), resolution.getScaledHeight());
        // The open chat starts after the timestamp and reserves space for its scrollbar.
        int panelWidth = MathHelper.floor_float((float) (layout.right() - layout.messageX() - 12) / scale);
        return Math.max(20, Math.min(vanillaWidth, panelWidth));
    }

    public int func_146246_g()
    {
        return func_146243_b(this.func_146241_e() ? this.field_146247_f.gameSettings.chatHeightFocused : this.field_146247_f.gameSettings.chatHeightUnfocused);
    }

    public float func_146244_h()
    {
        return this.field_146247_f.gameSettings.chatScale;
    }

    public static int func_146233_a(float p_146233_0_)
    {
        short var1 = 320;
        byte var2 = 40;
        return MathHelper.floor_float(p_146233_0_ * (float)(var1 - var2) + (float)var2);
    }

    public static int func_146243_b(float p_146243_0_)
    {
        short var1 = 180;
        byte var2 = 20;
        return MathHelper.floor_float(p_146243_0_ * (float)(var1 - var2) + (float)var2);
    }

    public int func_146232_i()
    {
        if (this.func_146241_e()) {
            ScaledResolution resolution = new ScaledResolution(this.field_146247_f,
                    this.field_146247_f.displayWidth, this.field_146247_f.displayHeight);
            VigoriaChatLayout layout = new VigoriaChatLayout(this.field_146247_f,
                    resolution.getScaledWidth(), resolution.getScaledHeight());
            return layout.visibleRows(this.func_146244_h());
        }
        return this.func_146246_g() / CLOSED_MESSAGE_STEP;
    }
}
