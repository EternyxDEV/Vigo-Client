package fr.vigoria.client.battlepass.gui.reward;

import org.lwjgl.input.Keyboard;

import com.google.gson.JsonObject;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.battlepass.packets.AddRewardPacket;
import fr.vigoria.client.battlepass.types.BattleRarety;
import fr.vigoria.client.battlepass.types.RewardType;
import fr.vigoria.client.guis.old.added.HScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.EnumChatFormatting;


public class GuiEditReward extends HScreen {

    // private GuiTextField palierTextField, nameTextField, imgTextfield, moneyTextField, commandTextField;
    //private String palierTxt, nameTxt, imgTxt, moneyTxt, commandTxt = "";

    protected GuiScreen GuiParent;
    private GuiTextField palier;
    private GuiTextField name;
    private GuiTextField img;
    private GuiTextField money;
    private GuiTextField command;
    private String palierTxt;
    private String nameTxt;
    private String imgTxt;
    private String moneyTxt;
    private String commandTxt;

    private boolean isPremium;
    private GuiButton premium, rarity, type;
    private int rarityInt;
    private int typeInt;
    private String table;
    private int id;


    public GuiEditReward(int palier, String name, String image, Double money, String command, boolean isPremium, int rarityInt, int typeInt, String table, int id) {
        this.palierTxt = Integer.toString(palier);
        this.nameTxt = name;
        this.imgTxt = image;
        int moneytempo = money.intValue();
        this.moneyTxt = Integer.toString(moneytempo);
        this.commandTxt = command;
        this.isPremium = isPremium;
        this.rarityInt = rarityInt;
        this.typeInt = typeInt;
        this.table = table;
        this.id = id;

    }

    /**
     * Called from the main game loop to update the screen.
     */
    public void updateScreen() {
        if (!palier.isFocused() && palierTxt.length() > 0) {
            palier.setText(palierTxt);
        }
        if (!name.isFocused() && nameTxt.length() > 0) {
            name.setText(nameTxt);
        }
        if (!img.isFocused() && imgTxt.length() > 0) {
            img.setText(imgTxt);
        }
        if (!money.isFocused() && moneyTxt.length() > 0) {
            money.setText(moneyTxt);
        }
        if (!command.isFocused() && commandTxt.length() > 0) {
            command.setText(commandTxt);
        }


    }

    /**
     * Returns true if this GUI should pause the game when it is displayed in single-player
     */
    public boolean doesGuiPauseGame() {
        return false;
    }

    /**
     * Fired when a key is typed. This is the equivalent of KeyListener.keyTyped(KeyEvent e).
     */
    protected void keyTyped(char c, int i) {

        palier.textboxKeyTyped(c, i);
        if (palier.isFocused() && (c != '\r')) {
            palierTxt = palier.getText();
        }
        name.textboxKeyTyped(c, i);
        if (name.isFocused() && (c != '\r')) {
            nameTxt = name.getText();
        }
        img.textboxKeyTyped(c, i);
        if (img.isFocused() && (c != '\r')) {
            imgTxt = img.getText();
        }
        money.textboxKeyTyped(c, i);
        if (money.isFocused() && (c != '\r')) {
            moneyTxt = money.getText();
        }
        command.textboxKeyTyped(c, i);
        if (command.isFocused() && (c != '\r')) {
            commandTxt = command.getText();
        }
        //RETURN TO LOGIN WHILE PRESS ESC

        if (i == 1) {
            this.mc.displayGuiScreen(GuiParent);
        }

    }

    /**
     * Adds the buttons (and other controls) to the screen in question.
     */
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        int var3 = this.height / 4;

        this.palier = new GuiTextField(fontRendererObj, 160, 45, 50, 20);
        this.palier.func_146203_f(32767);
        this.palier.setFocused(false);

        this.name = new GuiTextField(fontRendererObj, 20, 45, 100, 20);
        this.name.func_146203_f(32767);
        this.name.setFocused(false);

        this.img = new GuiTextField(fontRendererObj, 20, 90, 100, 20);
        this.img.func_146203_f(32767);
        this.img.setFocused(false);

        this.money = new GuiTextField(fontRendererObj, 160, 90, 50, 20);
        this.money.func_146203_f(32767);
        this.money.setFocused(false);

        this.command = new GuiTextField(fontRendererObj, 20, 130, 190, 20);
        this.command.func_146203_f(32767);
        this.command.setFocused(false);


        premium = new GuiButton(1, 240, 45, 75, 20, isPremium ? "§6Premium" : "§8Gratuit");
        this.buttonList.add(premium);

        rarity = new GuiButton(2, 240, 90, 75, 20, getRarity());
        this.buttonList.add(rarity);

        type = new GuiButton(3, 240, 130, 75, 20, getType());
        this.buttonList.add(type);

        this.buttonList.add(new GuiButton(4, (width / 3) - (75 / 2), 180, 75, 20, EnumChatFormatting.GREEN + "EDITER"));
        this.buttonList.add(new GuiButton(5, (width / 2) - (75 / 2) , 180, 75, 20, EnumChatFormatting.RED + "SUPPRIMER"));

    }


    protected void actionPerformed(GuiButton btn) {
        if (btn.id == 1) {
            this.isPremium = !this.isPremium;
            this.premium.displayString = isPremium ? "§6Premium" : "§8Gratuit";
        }
        if (btn.id == 2) {
            if (rarityInt == 0) {
                rarityInt = 3;
            } else {
                rarityInt -= 1;
            }
            this.rarity.displayString = getRarity();
        }
        if (btn.id == 3) {
            if (typeInt == 1) {
                typeInt = 8;
            } else {
                typeInt -= 1;
            }
            this.type.displayString = getType();
        }
        if (btn.id == 4) {
            try {
                JsonObject obj = new JsonObject();
                obj.addProperty("palier", Integer.parseInt(palierTxt));
                obj.addProperty("name", nameTxt);
                obj.addProperty("image", imgTxt);
                if (moneyTxt.isEmpty()) {
                    obj.addProperty("money", 0);
                } else {
                    obj.addProperty("money", Integer.parseInt(moneyTxt));
                }
                obj.addProperty("command", commandTxt);
                obj.addProperty("premium", isPremium);
                obj.addProperty("rarity", rarityInt);
                obj.addProperty("type", typeInt);

                obj.addProperty("playerName", this.mc.getSession().getUsername());
                obj.addProperty("action", "edit");
                obj.addProperty("table", this.table);
                obj.addProperty("id", this.id);
                String cmd = obj.toString();
                this.mc.thePlayer.sendQueue.addToSendQueue(new AddRewardPacket(cmd));
            } catch (Exception e) {
                System.out.println(e);
                Vigoria.getInstance().sendChatMessage("§6§l[HPass] §cLes informations donnée sont invalide §c(attention aux formats des données)§c, plus d'informations dans §cles logs.");
            }
            this.mc.displayGuiScreen(GuiParent);
        }
        if (btn.id == 5) {
            Minecraft.getMinecraft().displayGuiScreen((GuiScreen)null);
            Minecraft.getMinecraft().setIngameFocus();
            Minecraft.getMinecraft().thePlayer.sendChatMessage("/battlepass delete " + table + " " + id);
        }

    }


    /**
     * Draws the main menu panorama
     */


    public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {

        this.drawDefaultBackground();

        this.palier.drawTextBox();
        this.name.drawTextBox();
        this.img.drawTextBox();
        this.money.drawTextBox();
        this.command.drawTextBox();

        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Nom", 20, 30, 1);
        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Palier", 160, 30, 1);
        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Premium", 240, 30, 1);

        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Image", 20, 75, 1);
        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Money", 160, 75, 1);
        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Rareté", 240, 75, 1);

        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Commande", 20, 115, 1);
        drawString(this.fontRendererObj, EnumChatFormatting.WHITE + "Type", 240, 115, 1);

        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
    }

    protected void mouseClicked(int i, int j, int k) {
        super.mouseClicked(i, j, k);
        palier.mouseClicked(i, j, k);
        name.mouseClicked(i, j, k);
        img.mouseClicked(i, j, k);
        money.mouseClicked(i, j, k);
        command.mouseClicked(i, j, k);

    }

    private String getRarity() {
        String str = "";
        for (BattleRarety rarity : BattleRarety.values()) {
            if (rarity.value == rarityInt) {
                str = rarity.getRaretyColor() + rarity.raretyName;
            }
        }
        return str;
    }

    private String getType() {
        String str = "";
        for (RewardType type : RewardType.values()) {
            if (type.value == typeInt) {
                str = type.categoryColor + type.categoryName;
            }
        }
        return str;
    }


}
