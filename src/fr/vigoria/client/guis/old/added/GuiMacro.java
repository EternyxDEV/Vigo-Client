package fr.vigoria.client.guis.old.added;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fr.vigoria.client.guis.screens.Unsized;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;


public class GuiMacro extends GuiScreen implements Unsized {
    public static GuiTextField textc1;
    public static GuiTextField textc2;
    public static GuiTextField textc3;
    private GuiButton c1;
    private GuiButton c2;
    private GuiButton c3;
    private GuiButton c4;
    private GuiButton save;
    private GuiButton leave;
    private String m;
    private int nb;

    private GuiScreen parent;

    public GuiMacro(GuiScreen parent) {
        this.parent = parent;
        this.m = "c1";
        this.nb = 0;
    }
    
    public void drawScreen(final int p_73863_1_, final int p_73863_2_, final float p_73863_3_) { 
    	this.drawDefaultBackground();
    	this.textc1.drawTextBox();
        this.textc2.drawTextBox();
        this.textc3.drawTextBox();

        this.drawCenteredString(this.fontRendererObj, I18n.format("§cConfigurer vos macros" , new Object[0]), this.width / 2, this.height / 2 - 160, 0xff9b59b6);
        
        this.drawCenteredString(this.fontRendererObj, I18n.format("§eMacros n'1" , new Object[0]), this.width / 2, this.height / 2 - 135, 0xff9b59b6);
        this.drawCenteredString(this.fontRendererObj, I18n.format("§eMacros n'2" , new Object[0]), this.width / 2, this.height / 2 - 85, 0xff9b59b6);
        this.drawCenteredString(this.fontRendererObj, I18n.format("§eMacros n'3" , new Object[0]), this.width / 2, this.height / 2 - 35, 0xff9b59b6);
        
        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
    }
    
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }
    
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        this.textc1 = new GuiTextField(this.fontRendererObj, this.width / 2 - 50, this.height / 2 - 120, 100, 20);
        this.textc1.setFocused(false);
        this.textc2 = new GuiTextField(this.fontRendererObj, this.width / 2 - 50, this.height / 2 - 70, 100, 20);
        this.textc2.setFocused(false);
        this.textc3 = new GuiTextField(this.fontRendererObj, this.width / 2 - 50, this.height / 2 - 20, 100, 20);
        this.textc3.setFocused(false);
        
        this.buttonList.add(new GuiButton(3, this.width / 2 - 50, this.height /2 + 60 , 100, 20, I18n.format("§cSauvegarder")));
        this.buttonList.add(new GuiButton(25, this.width / 2 - 50, this.height / 2 + 90, 100, 20, I18n.format("§7Quitter")));
    }
    
    public void mouseClicked(final int i, final int j, final int k) {
        super.mouseClicked(i, j, k);
        this.textc1.mouseClicked(i, j, k);
        this.textc2.mouseClicked(i, j, k);
        this.textc3.mouseClicked(i, j, k);
    }
    
    protected void keyTyped(final char c, final int i) {
            if (this.textc1.isFocused()) {
                this.textc1.textboxKeyTyped(c, i);
            }
            else if (this.textc2.isFocused()) {
                this.textc2.textboxKeyTyped(c, i);
            }
            else if (this.textc3.isFocused()) {
                this.textc3.textboxKeyTyped(c, i);
            }
    }
    
    protected void actionPerformed(final GuiButton b) {
        switch (b.id) {
            case 3: {
                if (this.textc1.getText().isEmpty() && this.textc2.getText().isEmpty() && this.textc3.getText().isEmpty()) {
                    break;
                }
                try {
                    this.mc.setIngameFocus();
                    final FileWriter fw = new FileWriter(Minecraft.MacroCus);
                    final BufferedWriter bw = new BufferedWriter(fw);
                    bw.write(this.textc1.getText());
                    bw.newLine();
                    bw.write(this.textc2.getText());
                    bw.newLine();
                    bw.write(this.textc3.getText());
                    bw.close();
                }
                catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            }
            case 4: {
                this.mc.setIngameFocus();
                break;
            
            }
            case 20:
            	this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                break;
            case 25:
            	this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
            	break;
        }
    }
}
