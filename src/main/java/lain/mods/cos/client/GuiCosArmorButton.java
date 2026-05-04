package lain.mods.cos.client;

import java.util.Collections;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;

import org.lwjgl.opengl.GL11;

public class GuiCosArmorButton extends GuiButton {

    public GuiCosArmorButton(int arg0, int arg1, int arg2, int arg3, int arg4, String arg5) {
        super(arg0, arg1, arg2, arg3, arg4, arg5);
    }

    @Override
    public void drawButton(Minecraft mc, int x, int y) {
        if (this.visible) {
            FontRenderer fontrenderer = mc.fontRenderer;
            mc.getTextureManager()
                .bindTexture(GuiCosArmorInventory.texture);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            this.field_146123_n = x >= this.xPosition && y >= this.yPosition
                && x < this.xPosition + this.width
                && y < this.yPosition + this.height;
            int state = this.getHoverState(this.field_146123_n);
            GL11.glEnable(GL11.GL_BLEND);
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);
            GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);

            this.drawTexturedModalRect(this.xPosition, this.yPosition, state == 1 ? 0 : 10, 166, 10, 10);

            this.mouseDragged(mc, x, y);

            if (this.field_146123_n && this.enabled) {
                this.drawHoveringText(
                    Collections.singletonList(I18n.format(this.displayString)),
                    x,
                    y,
                    fontrenderer,
                    mc);
            }
        }
    }

    private void drawHoveringText(List<String> textLines, int x, int y, FontRenderer fontrenderer, Minecraft mc) {
        if (textLines.isEmpty()) return;

        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        RenderHelper.disableStandardItemLighting();

        int tooltipTextWidth = 0;
        for (String textLine : textLines) {
            int textLineWidth = fontrenderer.getStringWidth(textLine);
            if (textLineWidth > tooltipTextWidth) tooltipTextWidth = textLineWidth;
        }

        int tooltipX = x + 12;
        int tooltipY = y - 12;
        int tooltipHeight = 8;

        if (textLines.size() > 1) {
            tooltipHeight += 2 + (textLines.size() - 1) * 10;
        }

        if (mc.currentScreen != null) {
            if (tooltipX + tooltipTextWidth > mc.currentScreen.width) {
                tooltipX -= 28 + tooltipTextWidth;
            }

            if (tooltipY + tooltipHeight + 6 > mc.currentScreen.height) {
                tooltipY = mc.currentScreen.height - tooltipHeight - 6;
            }
        }

        float oldZLevel = this.zLevel;
        this.zLevel = 300.0F;
        int backgroundColor = 0xF0100010;
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY - 4,
            tooltipX + tooltipTextWidth + 3,
            tooltipY - 3,
            backgroundColor,
            backgroundColor);
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY + tooltipHeight + 3,
            tooltipX + tooltipTextWidth + 3,
            tooltipY + tooltipHeight + 4,
            backgroundColor,
            backgroundColor);
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY - 3,
            tooltipX + tooltipTextWidth + 3,
            tooltipY + tooltipHeight + 3,
            backgroundColor,
            backgroundColor);
        this.drawGradientRect(
            tooltipX - 4,
            tooltipY - 3,
            tooltipX - 3,
            tooltipY + tooltipHeight + 3,
            backgroundColor,
            backgroundColor);
        this.drawGradientRect(
            tooltipX + tooltipTextWidth + 3,
            tooltipY - 3,
            tooltipX + tooltipTextWidth + 4,
            tooltipY + tooltipHeight + 3,
            backgroundColor,
            backgroundColor);

        int borderColorStart = 0x505000FF;
        int borderColorEnd = (borderColorStart & 0xFEFEFE) >> 1 | borderColorStart & 0xFF000000;
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY - 3 + 1,
            tooltipX - 3 + 1,
            tooltipY + tooltipHeight + 3 - 1,
            borderColorStart,
            borderColorEnd);
        this.drawGradientRect(
            tooltipX + tooltipTextWidth + 2,
            tooltipY - 3 + 1,
            tooltipX + tooltipTextWidth + 3,
            tooltipY + tooltipHeight + 3 - 1,
            borderColorStart,
            borderColorEnd);
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY - 3,
            tooltipX + tooltipTextWidth + 3,
            tooltipY - 3 + 1,
            borderColorStart,
            borderColorStart);
        this.drawGradientRect(
            tooltipX - 3,
            tooltipY + tooltipHeight + 2,
            tooltipX + tooltipTextWidth + 3,
            tooltipY + tooltipHeight + 3,
            borderColorEnd,
            borderColorEnd);

        for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber) {
            fontrenderer.drawStringWithShadow(textLines.get(lineNumber), tooltipX, tooltipY, -1);

            if (lineNumber == 0) {
                tooltipY += 2;
            }

            tooltipY += 10;
        }

        this.zLevel = oldZLevel;
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        RenderHelper.enableStandardItemLighting();
        GL11.glEnable(GL11.GL_LIGHTING);
    }

}
