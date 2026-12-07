package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import fr.vigoria.client.guis.VigoriaMenuStyle;
import fr.vigoria.client.icons.ChatEmoji;
import fr.vigoria.client.icons.IconRenderer;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.Minecraft;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import tv.twitch.chat.ChatUserInfo;

public class GuiChat extends GuiScreen implements GuiYesNoCallback
{
    private static final String[] CHAT_TABS = {"Tout", "Public", "Faction", "Alliance", "Staff", "Admin"};
    private static volatile boolean staffChannelAccess;
    private static volatile boolean adminChannelAccess;
    private static final Set field_152175_f = Sets.newHashSet(new String[] {"http", "https"});
    private static final Logger logger = LogManager.getLogger();
    private String field_146410_g = "";
    private int field_146416_h = -1;
    private boolean field_146417_i;
    private boolean field_146414_r;
    private int field_146413_s;
    private List field_146412_t = new ArrayList();
    private URI field_146411_u;
    protected GuiTextField field_146415_a;
    private String field_146409_v = "";
    private VigoriaChatLayout chatLayout;
    private int selectedChatTab = 1;
    private boolean emojiPickerOpen;
    private int emojiAtlas;
    private int emojiPage;
    private static final int EMOJI_PICKER_WIDTH = 248;
    private static final int EMOJI_PICKER_HEIGHT = 151;
    private static final int EMOJI_COLUMNS = 10;
    private static final int EMOJI_ROWS = 4;
    private static final int EMOJI_PAGE_SIZE = EMOJI_COLUMNS * EMOJI_ROWS;
    private static final String __OBFID = "CL_00000682";

    public static void updateChannelAccess(byte[] payload) {
        if (payload == null || payload.length != 4 || payload[0] != 1) return;
        staffChannelAccess = payload[1] != 0;
        adminChannelAccess = payload[2] != 0;
        GuiScreen screen = Minecraft.getMinecraft().currentScreen;
        if (screen instanceof GuiChat) {
            int mode = payload[3];
            ((GuiChat) screen).selectedChatTab = mode == 1 ? 3 : mode == 2 ? 2
                    : mode == 3 ? 4 : mode == 4 ? 5 : 1;
        }
    }

    private int[] getVisibleTabs() {
        if (selectedChatTab == 4 && !staffChannelAccess || selectedChatTab == 5 && !adminChannelAccess) {
            selectedChatTab = 1;
        }
        if (staffChannelAccess && adminChannelAccess) return new int[] {0, 1, 2, 3, 4, 5};
        if (staffChannelAccess) return new int[] {0, 1, 2, 3, 4};
        if (adminChannelAccess) return new int[] {0, 1, 2, 3, 5};
        return new int[] {0, 1, 2, 3};
    }

    public GuiChat() {}

    public GuiChat(String p_i1024_1_)
    {
        this.field_146409_v = p_i1024_1_;
    }

    /**
     * Adds the buttons (and other controls) to the screen in question.
     */
    public void initGui()
    {
        Keyboard.enableRepeatEvents(true);
        emojiPickerOpen = false;
        staffChannelAccess = false;
        adminChannelAccess = false;
        if (this.mc.getNetHandler() != null) {
            this.mc.getNetHandler().addToSendQueue(new C17PacketCustomPayload("REGISTER",
                    "Vigoria|Chat".getBytes(java.nio.charset.StandardCharsets.UTF_8)));
            this.mc.getNetHandler().addToSendQueue(new C17PacketCustomPayload("Vigoria|Chat", new byte[] {'?'}));
        }
        this.field_146416_h = this.mc.ingameGUI.getChatGUI().func_146238_c().size();
        this.chatLayout = new VigoriaChatLayout(this.mc, this.width, this.height);
        this.mc.ingameGUI.getChatGUI().func_146245_b();
        this.field_146415_a = new GuiTextField(this.fontRendererObj, chatLayout.left + 63,
                chatLayout.inputTop() + 8, Math.max(50, chatLayout.width - 122), 12);
        this.field_146415_a.func_146203_f(100);
        this.field_146415_a.func_146185_a(false);
        this.field_146415_a.setFocused(true);
        this.field_146415_a.setText(this.field_146409_v);
        this.field_146415_a.func_146205_d(false);
    }

    /**
     * "Called when the screen is unloaded. Used to disable keyboard repeat events."
     */
    public void onGuiClosed()
    {
        Keyboard.enableRepeatEvents(false);
        this.mc.ingameGUI.getChatGUI().resetScroll();
    }

    /**
     * Called from the main game loop to update the screen.
     */
    public void updateScreen()
    {
        this.field_146415_a.updateCursorCounter();
    }

    /**
     * Fired when a key is typed. This is the equivalent of KeyListener.keyTyped(KeyEvent e).
     */
    protected void keyTyped(char p_73869_1_, int p_73869_2_)
    {
        this.field_146414_r = false;

        if (p_73869_2_ == 15)
        {
            this.func_146404_p_();
        }
        else
        {
            this.field_146417_i = false;
        }

        if (p_73869_2_ == 1)
        {
            if (emojiPickerOpen) {
                emojiPickerOpen = false;
                return;
            }
            this.mc.displayGuiScreen((GuiScreen)null);
        }
        else if (p_73869_2_ != 28 && p_73869_2_ != 156)
        {
            if (p_73869_2_ == 200)
            {
                this.func_146402_a(-1);
            }
            else if (p_73869_2_ == 208)
            {
                this.func_146402_a(1);
            }
            else if (p_73869_2_ == 201)
            {
                this.mc.ingameGUI.getChatGUI().func_146229_b(this.mc.ingameGUI.getChatGUI().func_146232_i() - 1);
            }
            else if (p_73869_2_ == 209)
            {
                this.mc.ingameGUI.getChatGUI().func_146229_b(-this.mc.ingameGUI.getChatGUI().func_146232_i() + 1);
            }
            else
            {
                this.field_146415_a.textboxKeyTyped(p_73869_1_, p_73869_2_);
            }
        }
        else
        {
            String var3 = this.field_146415_a.getText().trim();

            if (var3.length() > 0)
            {
                this.func_146403_a(var3);
            }

            this.mc.displayGuiScreen((GuiScreen)null);
        }
    }

    public void func_146403_a(String p_146403_1_)
    {
        this.mc.ingameGUI.getChatGUI().func_146239_a(p_146403_1_);
        this.mc.thePlayer.sendChatMessage(p_146403_1_);
    }

    /**
     * Handles mouse input.
     */
    public void handleMouseInput()
    {
        super.handleMouseInput();
        int var1 = Mouse.getEventDWheel();

        if (var1 != 0)
        {
            if (var1 > 1)
            {
                var1 = 1;
            }

            if (var1 < -1)
            {
                var1 = -1;
            }

            if (!isShiftKeyDown())
            {
                var1 *= 7;
            }

            this.mc.ingameGUI.getChatGUI().func_146229_b(var1);
        }
    }

    /**
     * Called when the mouse is clicked.
     */
    protected void mouseClicked(int p_73864_1_, int p_73864_2_, int p_73864_3_)
    {
        if (p_73864_3_ == 0 && chatLayout != null) {
            if (emojiPickerOpen) {
                if (handleEmojiPickerClick(p_73864_1_, p_73864_2_)) return;
                emojiPickerOpen = false;
            }
            if (VigoriaMenuStyle.inside(p_73864_1_, p_73864_2_, chatLayout.right() - 21, chatLayout.top + 2, 19, 17)) {
                this.field_146409_v = this.field_146415_a.getText();
                this.mc.displayGuiScreen(new ScreenChatOptions(this, this.mc.gameSettings));
                return;
            }
            if (VigoriaMenuStyle.inside(p_73864_1_, p_73864_2_, chatLayout.right() - 27,
                    chatLayout.inputTop() + 4, 20, 18)) {
                emojiPickerOpen = true;
                return;
            }
            int[] visibleTabs = getVisibleTabs();
            int tabWidth = (chatLayout.width - 30) / visibleTabs.length;
            for (int position = 0; position < visibleTabs.length; position++) {
                int i = visibleTabs[position];
                int tabX = chatLayout.left + 5 + position * tabWidth;
                if (!VigoriaMenuStyle.inside(p_73864_1_, p_73864_2_, tabX, chatLayout.top + 2, tabWidth, 18)) continue;
                selectedChatTab = i;
                this.mc.thePlayer.sendChatMessage("/f chat " + (i <= 1 ? "public" : i == 2 ? "faction" : i == 3 ? "alliance" : i == 4 ? "staff" : "admin"));
                return;
            }
        }
        if (p_73864_3_ == 0 && this.mc.gameSettings.chatLinks)
        {
            IChatComponent var4 = this.mc.ingameGUI.getChatGUI().func_146236_a(Mouse.getX(), Mouse.getY());

            if (var4 != null)
            {
                ClickEvent var5 = var4.getChatStyle().getChatClickEvent();

                if (var5 != null)
                {
                    if (isShiftKeyDown())
                    {
                        this.field_146415_a.func_146191_b(var4.getUnformattedTextForChat());
                    }
                    else
                    {
                        URI var6;

                        if (var5.getAction() == ClickEvent.Action.OPEN_URL)
                        {
                            try
                            {
                                var6 = new URI(var5.getValue());

                                if (!field_152175_f.contains(var6.getScheme().toLowerCase()))
                                {
                                    throw new URISyntaxException(var5.getValue(), "Unsupported protocol: " + var6.getScheme().toLowerCase());
                                }

                                if (this.mc.gameSettings.chatLinksPrompt)
                                {
                                    this.field_146411_u = var6;
                                    this.mc.displayGuiScreen(new GuiConfirmOpenLink(this, var5.getValue(), 0, false));
                                }
                                else
                                {
                                    this.func_146407_a(var6);
                                }
                            }
                            catch (URISyntaxException var7)
                            {
                                logger.error("Can\'t open url for " + var5, var7);
                            }
                        }
                        else if (var5.getAction() == ClickEvent.Action.OPEN_FILE)
                        {
                            var6 = (new File(var5.getValue())).toURI();
                            this.func_146407_a(var6);
                        }
                        else if (var5.getAction() == ClickEvent.Action.SUGGEST_COMMAND)
                        {
                            this.field_146415_a.setText(var5.getValue());
                        }
                        else if (var5.getAction() == ClickEvent.Action.RUN_COMMAND)
                        {
                            this.func_146403_a(var5.getValue());
                        }
                        else if (var5.getAction() == ClickEvent.Action.TWITCH_USER_INFO)
                        {
                            ChatUserInfo var8 = this.mc.func_152346_Z().func_152926_a(var5.getValue());

                            if (var8 != null)
                            {
                                this.mc.displayGuiScreen(new GuiTwitchUserMode(this.mc.func_152346_Z(), var8));
                            }
                            else
                            {
                                logger.error("Tried to handle twitch user but couldn\'t find them!");
                            }
                        }
                        else
                        {
                            logger.error("Don\'t know how to handle " + var5);
                        }
                    }

                    return;
                }
            }
        }

        this.field_146415_a.mouseClicked(p_73864_1_, p_73864_2_, p_73864_3_);
        super.mouseClicked(p_73864_1_, p_73864_2_, p_73864_3_);
    }

    public void confirmClicked(boolean p_73878_1_, int p_73878_2_)
    {
        if (p_73878_2_ == 0)
        {
            if (p_73878_1_)
            {
                this.func_146407_a(this.field_146411_u);
            }

            this.field_146411_u = null;
            this.mc.displayGuiScreen(this);
        }
    }

    private void func_146407_a(URI p_146407_1_)
    {
        try
        {
            Class var2 = Class.forName("java.awt.Desktop");
            Object var3 = var2.getMethod("getDesktop", new Class[0]).invoke((Object)null, new Object[0]);
            var2.getMethod("browse", new Class[] {URI.class}).invoke(var3, new Object[] {p_146407_1_});
        }
        catch (Throwable var4)
        {
            logger.error("Couldn\'t open link", var4);
        }
    }

    public void func_146404_p_()
    {
        String var3;

        if (this.field_146417_i)
        {
            this.field_146415_a.func_146175_b(this.field_146415_a.func_146197_a(-1, this.field_146415_a.func_146198_h(), false) - this.field_146415_a.func_146198_h());

            if (this.field_146413_s >= this.field_146412_t.size())
            {
                this.field_146413_s = 0;
            }
        }
        else
        {
            int var1 = this.field_146415_a.func_146197_a(-1, this.field_146415_a.func_146198_h(), false);
            this.field_146412_t.clear();
            this.field_146413_s = 0;
            String var2 = this.field_146415_a.getText().substring(var1).toLowerCase();
            var3 = this.field_146415_a.getText().substring(0, this.field_146415_a.func_146198_h());
            this.func_146405_a(var3, var2);

            if (this.field_146412_t.isEmpty())
            {
                return;
            }

            this.field_146417_i = true;
            this.field_146415_a.func_146175_b(var1 - this.field_146415_a.func_146198_h());
        }

        if (this.field_146412_t.size() > 1)
        {
            StringBuilder var4 = new StringBuilder();

            for (Iterator var5 = this.field_146412_t.iterator(); var5.hasNext(); var4.append(var3))
            {
                var3 = (String)var5.next();

                if (var4.length() > 0)
                {
                    var4.append(", ");
                }
            }

            this.mc.ingameGUI.getChatGUI().func_146234_a(new ChatComponentText(var4.toString()), 1);
        }

        this.field_146415_a.func_146191_b((String)this.field_146412_t.get(this.field_146413_s++));
    }

    private void func_146405_a(String p_146405_1_, String p_146405_2_)
    {
        if (p_146405_1_.length() >= 1)
        {
            this.mc.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(p_146405_1_));
            this.field_146414_r = true;
        }
    }

    public void func_146402_a(int p_146402_1_)
    {
        int var2 = this.field_146416_h + p_146402_1_;
        int var3 = this.mc.ingameGUI.getChatGUI().func_146238_c().size();

        if (var2 < 0)
        {
            var2 = 0;
        }

        if (var2 > var3)
        {
            var2 = var3;
        }

        if (var2 != this.field_146416_h)
        {
            if (var2 == var3)
            {
                this.field_146416_h = var3;
                this.field_146415_a.setText(this.field_146410_g);
            }
            else
            {
                if (this.field_146416_h == var3)
                {
                    this.field_146410_g = this.field_146415_a.getText();
                }

                this.field_146415_a.setText((String)this.mc.ingameGUI.getChatGUI().func_146238_c().get(var2));
                this.field_146416_h = var2;
            }
        }
    }

    /**
     * Draws the screen and all the components in it.
     */
    public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_)
    {
        if (chatLayout == null) chatLayout = new VigoriaChatLayout(this.mc, this.width, this.height);
        int bodyAlpha = (int)(0xD5 * (this.mc.gameSettings.chatOpacity * 0.9F + 0.1F));
        VigoriaMenuStyle.rounded(chatLayout.left, chatLayout.top, chatLayout.width, chatLayout.height,
                bodyAlpha << 24 | 0x1B1B1E);
        VigoriaMenuStyle.rounded(chatLayout.left + 1, chatLayout.top + 1, chatLayout.width - 2, 20, 0xCC262629);
        int[] visibleTabs = getVisibleTabs();
        int tabWidth = (chatLayout.width - 30) / visibleTabs.length;
        for (int position = 0; position < visibleTabs.length; position++) {
            int i = visibleTabs[position];
            int tabX = chatLayout.left + 5 + position * tabWidth;
            String label = fontRendererObj.trimStringToWidth(CHAT_TABS[i], tabWidth - 3);
            int color = i == selectedChatTab ? VigoriaMenuStyle.TEXT : VigoriaMenuStyle.MUTED;
            fontRendererObj.drawStringWithShadow(label, tabX + (tabWidth - fontRendererObj.getStringWidth(label)) / 2,
                    chatLayout.top + 7, color);
            if (i == selectedChatTab) drawRect(tabX + 5, chatLayout.top + 19, tabX + tabWidth - 5,
                    chatLayout.top + 20, VigoriaMenuStyle.ACCENT);
        }
        fontRendererObj.drawStringWithShadow("⚙", chatLayout.right() - 17, chatLayout.top + 6, VigoriaMenuStyle.MUTED);
        this.mc.ingameGUI.getChatGUI().drawOpenChat(chatLayout);
        VigoriaMenuStyle.rounded(chatLayout.left + 2, chatLayout.inputTop(), chatLayout.width - 4, 25, 0xE0262629);
        drawRect(chatLayout.left + 5, chatLayout.inputTop(), chatLayout.right() - 5,
                chatLayout.inputTop() + 1, 0x664A4A4D);
        String channel = selectedChatTab == 2 ? "Faction" : selectedChatTab == 3 ? "Alliance"
                : selectedChatTab == 4 ? "Staff" : selectedChatTab == 5 ? "Admin" : "Public";
        fontRendererObj.drawStringWithShadow(channel + " ›", chatLayout.left + 9,
                chatLayout.inputTop() + 9, VigoriaMenuStyle.MUTED);
        this.field_146415_a.drawTextBox();
        String count = this.field_146415_a.getText().length() + "/100";
        fontRendererObj.drawStringWithShadow(count, chatLayout.right() - 34 - fontRendererObj.getStringWidth(count),
                chatLayout.inputTop() + 9, VigoriaMenuStyle.MUTED);
        int emojiButtonX = chatLayout.right() - 27;
        int emojiButtonY = chatLayout.inputTop() + 4;
        boolean emojiHovered = VigoriaMenuStyle.inside(p_73863_1_, p_73863_2_, emojiButtonX, emojiButtonY, 20, 18);
        VigoriaMenuStyle.rounded(emojiButtonX, emojiButtonY, 20, 18,
                emojiPickerOpen ? 0xBB493333 : emojiHovered ? 0xA13D3030 : 0x40201C1C);
        IconRenderer.renderEmoji(ChatEmoji.at(0, 0), chatLayout.right() - 21,
                chatLayout.inputTop() + 7, 12, 12, 1.0F);
        if (emojiPickerOpen) drawEmojiPicker(p_73863_1_, p_73863_2_);
        IChatComponent var4 = this.mc.ingameGUI.getChatGUI().func_146236_a(Mouse.getX(), Mouse.getY());

        if (var4 != null && var4.getChatStyle().getChatHoverEvent() != null)
        {
            HoverEvent var5 = var4.getChatStyle().getChatHoverEvent();

            if (var5.getAction() == HoverEvent.Action.SHOW_ITEM)
            {
                ItemStack var6 = null;

                try
                {
                    NBTBase var7 = JsonToNBT.func_150315_a(var5.getValue().getUnformattedText());

                    if (var7 != null && var7 instanceof NBTTagCompound)
                    {
                        var6 = ItemStack.loadItemStackFromNBT((NBTTagCompound)var7);
                    }
                }
                catch (NBTException var11)
                {
                    ;
                }

                if (var6 != null)
                {
                    this.func_146285_a(var6, p_73863_1_, p_73863_2_);
                }
                else
                {
                    this.func_146279_a(EnumChatFormatting.RED + "Invalid Item!", p_73863_1_, p_73863_2_);
                }
            }
            else if (var5.getAction() == HoverEvent.Action.SHOW_TEXT)
            {
                this.func_146283_a(Splitter.on("\n").splitToList(var5.getValue().getFormattedText()), p_73863_1_, p_73863_2_);
            }
            else if (var5.getAction() == HoverEvent.Action.SHOW_ACHIEVEMENT)
            {
                StatBase var12 = StatList.func_151177_a(var5.getValue().getUnformattedText());

                if (var12 != null)
                {
                    IChatComponent var13 = var12.func_150951_e();
                    ChatComponentTranslation var8 = new ChatComponentTranslation("stats.tooltip.type." + (var12.isAchievement() ? "achievement" : "statistic"), new Object[0]);
                    var8.getChatStyle().setItalic(Boolean.valueOf(true));
                    String var9 = var12 instanceof Achievement ? ((Achievement)var12).getDescription() : null;
                    ArrayList var10 = Lists.newArrayList(new String[] {var13.getFormattedText(), var8.getFormattedText()});

                    if (var9 != null)
                    {
                        var10.addAll(this.fontRendererObj.listFormattedStringToWidth(var9, 150));
                    }

                    this.func_146283_a(var10, p_73863_1_, p_73863_2_);
                }
                else
                {
                    this.func_146279_a(EnumChatFormatting.RED + "Invalid statistic/achievement!", p_73863_1_, p_73863_2_);
                }
            }

            GL11.glDisable(GL11.GL_LIGHTING);
        }

        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
    }

    private int emojiPickerX() {
        return Math.max(4, Math.min(chatLayout.right() - EMOJI_PICKER_WIDTH, this.width - EMOJI_PICKER_WIDTH - 4));
    }

    private int emojiPickerY() {
        return Math.max(4, chatLayout.inputTop() - EMOJI_PICKER_HEIGHT - 4);
    }

    private void drawEmojiPicker(int mouseX, int mouseY) {
        int x = emojiPickerX();
        int y = emojiPickerY();
        VigoriaMenuStyle.rounded(x, y, EMOJI_PICKER_WIDTH, EMOJI_PICKER_HEIGHT, 0xF01B1B1E);
        VigoriaMenuStyle.rounded(x + 4, y + 4, EMOJI_PICKER_WIDTH - 8, 20, 0xCC262629);
        String[] tabs = {"Émojis 1", "Émojis 2", "Drapeaux"};
        for (int i = 0; i < tabs.length; i++) {
            int tx = x + 7 + i * 78;
            VigoriaMenuStyle.button(fontRendererObj, tabs[i], tx, y + 5, 75, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, tx, y + 5, 75, 18), emojiAtlas == i, false);
        }
        int gridX = x + 7;
        int gridY = y + 29;
        for (int i = 0; i < EMOJI_PAGE_SIZE; i++) {
            int index = emojiPage * EMOJI_PAGE_SIZE + i;
            ChatEmoji emoji = ChatEmoji.at(emojiAtlas, index);
            if (emoji == null) continue;
            int cellX = gridX + (i % EMOJI_COLUMNS) * 23;
            int cellY = gridY + (i / EMOJI_COLUMNS) * 23;
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, cellX, cellY, 22, 22);
            VigoriaMenuStyle.rounded(cellX, cellY, 21, 21, hovered ? 0xBB493333 : 0x80201C1C);
            IconRenderer.renderEmoji(emoji, cellX + 3, cellY + 3, 15, 15, 1.0F);
        }
        int pageCount = (ChatEmoji.getCount(emojiAtlas) + EMOJI_PAGE_SIZE - 1) / EMOJI_PAGE_SIZE;
        int footerY = y + 127;
        VigoriaMenuStyle.button(fontRendererObj, "‹", x + 77, footerY, 25, 18,
                VigoriaMenuStyle.inside(mouseX, mouseY, x + 77, footerY, 25, 18), false, false);
        String pageText = (emojiPage + 1) + " / " + pageCount;
        fontRendererObj.drawStringWithShadow(pageText, x + (EMOJI_PICKER_WIDTH - fontRendererObj.getStringWidth(pageText)) / 2,
                footerY + 5, VigoriaMenuStyle.MUTED);
        VigoriaMenuStyle.button(fontRendererObj, "›", x + 146, footerY, 25, 18,
                VigoriaMenuStyle.inside(mouseX, mouseY, x + 146, footerY, 25, 18), false, false);
    }

    private boolean handleEmojiPickerClick(int mouseX, int mouseY) {
        int x = emojiPickerX();
        int y = emojiPickerY();
        for (int i = 0; i < ChatEmoji.getAtlasCount(); i++) {
            int tx = x + 7 + i * 78;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, tx, y + 5, 75, 18)) {
                emojiAtlas = i;
                emojiPage = 0;
                return true;
            }
        }
        int gridX = x + 7;
        int gridY = y + 29;
        for (int i = 0; i < EMOJI_PAGE_SIZE; i++) {
            int index = emojiPage * EMOJI_PAGE_SIZE + i;
            ChatEmoji emoji = ChatEmoji.at(emojiAtlas, index);
            if (emoji == null) continue;
            int cellX = gridX + (i % EMOJI_COLUMNS) * 23;
            int cellY = gridY + (i / EMOJI_COLUMNS) * 23;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, cellX, cellY, 22, 22)) {
                this.field_146415_a.func_146191_b(emoji.getCode());
                this.field_146409_v = this.field_146415_a.getText();
                this.field_146415_a.setFocused(true);
                emojiPickerOpen = false;
                return true;
            }
        }
        int footerY = y + 127;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 77, footerY, 25, 18)) {
            emojiPage = Math.max(0, emojiPage - 1);
            return true;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 146, footerY, 25, 18)) {
            int pageCount = (ChatEmoji.getCount(emojiAtlas) + EMOJI_PAGE_SIZE - 1) / EMOJI_PAGE_SIZE;
            emojiPage = Math.min(pageCount - 1, emojiPage + 1);
            return true;
        }
        return VigoriaMenuStyle.inside(mouseX, mouseY, x, y, EMOJI_PICKER_WIDTH, EMOJI_PICKER_HEIGHT);
    }

    public void func_146406_a(String[] p_146406_1_)
    {
        if (this.field_146414_r)
        {
            this.field_146417_i = false;
            this.field_146412_t.clear();
            String[] var2 = p_146406_1_;
            int var3 = p_146406_1_.length;

            for (int var4 = 0; var4 < var3; ++var4)
            {
                String var5 = var2[var4];

                if (var5.length() > 0)
                {
                    this.field_146412_t.add(var5);
                }
            }

            String var6 = this.field_146415_a.getText().substring(this.field_146415_a.func_146197_a(-1, this.field_146415_a.func_146198_h(), false));
            String var7 = StringUtils.getCommonPrefix(p_146406_1_);

            if (var7.length() > 0 && !var6.equalsIgnoreCase(var7))
            {
                this.field_146415_a.func_146175_b(this.field_146415_a.func_146197_a(-1, this.field_146415_a.func_146198_h(), false) - this.field_146415_a.func_146198_h());
                this.field_146415_a.func_146191_b(var7);
            }
            else if (this.field_146412_t.size() > 0)
            {
                this.field_146417_i = true;
                this.func_146404_p_();
            }
        }
    }

    /**
     * Returns true if this GUI should pause the game when it is displayed in single-player
     */
    public boolean doesGuiPauseGame()
    {
        return false;
    }
}
