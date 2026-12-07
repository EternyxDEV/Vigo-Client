package fr.vigoria.client.reserve;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.lwjgl.opengl.GL11;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.guis.old.buttons.GuiReserveButton;
import fr.vigoria.client.guis.old.buttons.GuiTexturedButton;
import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.packets.PacketServerReserve;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.util.ChatComponentText;

public class GuiReserve extends GuiScreen {


    /*
     *  FIELDS
     */

    private List<ReserveItem> items;
    private GuiTexturedButton button;
    private GuiTextField textField;
    private ReserveItem current;

    /*
     *  CONSTRUCTOR
     */

    public GuiReserve(List<ReserveItem> items) {

        this.items = items;
    }

    /*
     *  METHODS
     */

    @Override
    public void initGui() {

        this.buttonList.clear();

        this.textField = new GuiTextField(this.mc.fontRenderer, this.width / 2 + 115, this.height / 2 + 40, 40, 20);
        this.textField.setFocused(true);
        this.textField.func_146185_a(false);

        this.buttonList.add(new GuiTexturedButton(0, this.width / 2 + 164, this.height / 2 - 114, 20, 20, "close", null));
        this.buttonList.add(this.button = new GuiTexturedButton(1, this.width / 2 + 75, this.height / 2 + 60, 100, 27, "recup", null));
        
        int x = 0;
        int y = 0;

        for(ReserveItem items : this.items) {

            this.buttonList.add(new GuiReserveButton(2, this.width / 2 - 175 + x, this.height / 2 - 70 + y, items));
            x += 83;
            
            if(x == 249 && y == 132)
            	return;
            
            if(x == 249) {

                x = 0;
                y += 33;
            }
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) {

        if(button.id == 0) {

            this.mc.displayGuiScreen(null);
            this.mc.setIngameFocus();

        } else if(button.id == 1) {

            try {
            	
            	if(this.current.getCount() >= Integer.valueOf(this.textField.getText())) {
            		
            		this.mc.thePlayer.sendQueue.addToSendQueue(new PacketServerReserve(this.current.getItem(), Integer.valueOf(this.textField.getText())));
                    this.mc.thePlayer.addChatMessage(new ChatComponentText("§eVous venez de récupérer §d§l" + Integer.valueOf(this.textField.getText()) + " " + this.current.getItem().getDisplayName() + " §e!"));
            	}

            } catch (NumberFormatException e) { }

        } else if(button.id == 2) {

            if(!Vigoria.getInstance().isMinage()) {

                this.current = ((GuiReserveButton) button).getItem();
                this.textField.setFocused(true);
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float tick) {

        this.drawDefaultBackground();

        GL11.glEnable(GL11.GL_BLEND);
        


        ElementBlock background = new ElementBlock(this.width / 2 - 190, this.height / 2 - 120, 380, 240, Colors.BLACK, 0.8F);
        background.display();

        ElementBlock titleBackground = new ElementBlock(this.width / 2 - 190, this.height / 2 - 120, 380, 30, Colors.ORANGE, 1.0F);
        titleBackground.display();
        
        ElementBlock backgroundItems = new ElementBlock(this.width / 2 - 185, this.height / 2 - 80, 250, 190, Colors.ORANGE, 0.85F);
        backgroundItems.display();

        ElementText reserveText = new ElementText("§e§lRéserve", this.width / 2 - 15 - (Utils.getStringWidth("§eRéserve") / 2), this.height / 2 - 110);
        reserveText.setSize(TextSize.LARGE);
        reserveText.display();
        
        
        if(this.current != null) {

            if(!this.button.field_146125_m)
                this.button.field_146125_m = true;

            GL11.glPushMatrix();
            GL11.glScalef(2F, 2F, 2F);
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glEnable(GL11.GL_LIGHTING);
            GL11.glEnable(GL11.GL_DEPTH_TEST);
            new RenderItem().renderItemAndEffectIntoGUI(this.mc.fontRenderer, this.mc.getTextureManager(), this.current.getItem(), this.width / 4 + 55, this.height / 4 - 25);
            new RenderItem().renderItemOverlayIntoGUI(this.mc.fontRenderer, this.mc.getTextureManager(), this.current.getItem(), this.width / 4 + 55, this.height / 4 - 25, String.valueOf(this.current.getCount()));
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            GL11.glDisable(GL11.GL_LIGHTING);
            GL11.glDisable(GL11.GL_BLEND);
            GL11.glPopMatrix();

            
            ElementBlock backgroundTextBox = new ElementBlock(this.width / 2 + 75, this.height / 2 + 33, 100, 20, Colors.BLACK, 0.8F);
            backgroundTextBox.display();
            
            this.textField.drawTextBox();

        } else {
        	
    		String informationsValueRed = "Sélectionner un objet pour le récupérer. Uniquement sur le serveur Faction !";
    		List<String> lines = Utils.truncateText(informationsValueRed, 22);
    		for(int count = 0; count < lines.size(); count++) {
    			String line = "&e" + lines.get(count);
    			int heightModifier = this.height / 2 - 15 + (count * 10);
    			ElementText information = new ElementText(line, this.width / 2 + 134 - (Utils.getStringWidth(line) / 2), heightModifier + 5);
    			information.display();
    		}

            this.button.field_146125_m = false;
        }

        GL11.glColor4f(1F, 1F, 1F, 1F);

        super.drawScreen(mouseX, mouseY, tick);
    }

    @Override
    protected void mouseClicked(int p_73864_1_, int p_73864_2_, int p_73864_3_) {

        this.textField.mouseClicked(p_73864_1_, p_73864_2_, p_73864_3_);

        super.mouseClicked(p_73864_1_, p_73864_2_, p_73864_3_);
    }

    @Override
    protected void keyTyped(char p_73869_1_, int p_73869_2_) {

        if(this.textField.isFocused()) {       	
        	
        	System.out.println(p_73869_2_);
        	
        	if(!StringUtils.isNumeric(p_73869_1_+"") && p_73869_2_ != 14) return;
        	
        	if((StringUtils.isNumeric(textField.getText()) || this.textField.getText().equals("") || this.textField.getText().equals(" "))) {
        		
                try {

                	this.textField.textboxKeyTyped(p_73869_1_, p_73869_2_);
                	
                    int amount = Integer.valueOf(this.textField.getText());

                    if(this.current != null) {

                        if(amount > this.current.getCount()) {
                        	
                        	this.textField.setText(String.valueOf(this.current.getCount()));
                        }
                            
                    }

                } catch (NumberFormatException e) { }
        	}
        }
    }
}
